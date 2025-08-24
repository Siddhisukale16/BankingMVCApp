package com.aurionpro.controller;

import com.aurionpro.model.User;
import com.aurionpro.model.Transaction;
import com.aurionpro.service.UserService;
import com.aurionpro.service.AuthService;
import com.aurionpro.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@WebServlet("/auth")
public class AuthController extends HttpServlet {

    private UserService userService;
    private TransactionService transactionService;
    private AuthService authService;

    @Override
    public void init() throws ServletException {
        try {
            authService = new AuthService();
            userService = new UserService();
            transactionService = new TransactionService();
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp); 
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action == null) {
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        try {
            switch (action) {
                case "login":
                    login(req, resp);
                    break;
                case "logout":
                    logout(req, resp);
                    break;
                case "resetPasswordPage":
                    req.getRequestDispatcher("/WEB-INF/views/resetPassword.jsp").forward(req, resp);
                    break;
                case "resetPassword":
                    resetPassword(req, resp); 
                    break;
                case "deposit":
                    deposit(req, resp);
                    break;
                case "withdraw":
                    withdraw(req, resp);
                    break;
                case "transfer":
                    transfer(req, resp);
                    break;
                case "passbook":
                    passbook(req, resp);
                    break;
                case "dashboard":
                    showDashboard(req, resp);
                    break;
                default:
                    req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    //  LOGIN
    private void login(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = authService.authenticate(username, password);

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            if (user.isMustChangePassword()) {
                
                resp.sendRedirect(req.getContextPath() + "/auth?action=resetPasswordPage");
                return;
            }

            resp.sendRedirect(req.getContextPath() + "/auth?action=dashboard");
        } else {
            req.setAttribute("error", "Invalid username or password");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }

    //  LOGOUT
    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/auth");
    }

    // RESET PASSWORD 
    private void resetPassword(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        User user = (User) session.getAttribute("user");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        if (newPassword == null || confirmPassword == null || !newPassword.equals(confirmPassword)) {
            req.setAttribute("error", "Passwords do not match!");
            req.getRequestDispatcher("/WEB-INF/views/resetPassword.jsp").forward(req, resp);
            return;
        }

        boolean success = userService.resetPassword(user.getAccountNo(), newPassword);
        if (success) {
            user.setMustChangePassword(false); // update flag in session
            session.setAttribute("user", user);
            resp.sendRedirect(req.getContextPath() + "/auth?action=dashboard");
        } else {
            req.setAttribute("error", "Failed to update password.");
            req.getRequestDispatcher("/WEB-INF/views/resetPassword.jsp").forward(req, resp);
        }
    }

    //  DEPOSIT
    private void deposit(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        double amount = Double.parseDouble(req.getParameter("amount"));
        boolean success = transactionService.deposit(user.getAccountNo(), amount);

        if (success) {
            user.setBalance(user.getBalance() + amount);
            req.getSession().setAttribute("user", user);
        } else {
            req.setAttribute("error", "Deposit failed.");
        }
        resp.sendRedirect(req.getContextPath() + "/auth?action=dashboard");
    }

    //  WITHDRAW
    private void withdraw(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        double amount = Double.parseDouble(req.getParameter("amount"));
        boolean success = transactionService.withdraw(user.getAccountNo(), amount);

        if (success) {
            user.setBalance(user.getBalance() - amount);
            req.getSession().setAttribute("user", user);
        } else {
            req.setAttribute("error", "Insufficient balance or withdrawal failed.");
        }
        resp.sendRedirect(req.getContextPath() + "/auth?action=dashboard");
    }

    //  TRANSFER
    private void transfer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        long toAccount = Long.parseLong(req.getParameter("toAccount"));
        double amount = Double.parseDouble(req.getParameter("amount"));

        boolean success = transactionService.transfer(user.getAccountNo(), toAccount, amount);

        if (success) {
            user.setBalance(user.getBalance() - amount);
            req.getSession().setAttribute("user", user);
        } else {
            req.setAttribute("error", "Transfer failed. Check balance or recipient account.");
        }
        resp.sendRedirect(req.getContextPath() + "/auth?action=dashboard");
    }

    //  PASSBOOK
    private void passbook(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        String startStr = req.getParameter("startDate");
        String endStr = req.getParameter("endDate");

        List<Transaction> transactions;
        if (startStr != null && endStr != null && !startStr.isEmpty() && !endStr.isEmpty()) {
            LocalDate start = LocalDate.parse(startStr);
            LocalDate end = LocalDate.parse(endStr);
            Timestamp startTs = Timestamp.valueOf(start.atStartOfDay());
            Timestamp endTs = Timestamp.valueOf(end.atTime(LocalTime.MAX));
            transactions = transactionService.getTransactionsByDateRange(user.getAccountNo(), startTs, endTs);
        } else {
            transactions = transactionService.getTransactionsByAccount(user.getAccountNo());
        }

        req.setAttribute("transactions", transactions);
        req.getRequestDispatcher("/WEB-INF/views/passbook.jsp").forward(req, resp);
    }

    // DASHBOARD
    private void showDashboard(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/customerDashboard.jsp").forward(req, resp);
        }
    }

   
    private User getLoggedInUser(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return null;
        }
        return (User) session.getAttribute("user");
    }
}
