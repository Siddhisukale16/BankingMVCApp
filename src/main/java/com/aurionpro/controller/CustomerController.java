package com.aurionpro.controller;

import com.aurionpro.model.User;
import com.aurionpro.model.Transaction;
import com.aurionpro.service.UserService;
import com.aurionpro.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/customer")
public class CustomerController extends HttpServlet {

    private UserService userService;
    private TransactionService transactionService;

    @Override
    public void init() throws ServletException {
        try {
            userService = new UserService();
            transactionService = new TransactionService();
        } catch (SQLException e) {
            throw new ServletException("Error initializing CustomerController", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "dashboard";

        try {
            switch (action) {
                case "dashboard":
                    dashboard(req, resp);
                    break;
                case "viewProfile":
                    viewProfile(req, resp);
                    break;
                case "resetPassword":
                    resetPassword(req, resp);
                    break;
                case "checkBalance":
                    checkBalance(req, resp);
                    break;
                case "viewTransactions":
                    viewTransactions(req, resp);
                    break;
                case "viewPassbook":
                    viewPassbook(req, resp);
                    break;
                default:
                    req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    //  Dashboard
    private void dashboard(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User loggedIn = getLoggedInUser(req, resp);
        if (loggedIn == null) return;

        User freshUser = userService.getUserByAccountNo(loggedIn.getAccountNo());
        req.setAttribute("user", freshUser);

        // show success/error messages if present in session
        HttpSession session = req.getSession(false);
        if (session.getAttribute("message") != null) {
            req.setAttribute("message", session.getAttribute("message"));
            session.removeAttribute("message");
        }
        if (session.getAttribute("error") != null) {
            req.setAttribute("error", session.getAttribute("error"));
            session.removeAttribute("error");
        }

        req.getRequestDispatcher("/WEB-INF/views/customerDashboard.jsp").forward(req, resp);
    }

    // Profile
    private void viewProfile(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;
        req.setAttribute("user", user);
        req.getRequestDispatcher("/WEB-INF/views/customerProfile.jsp").forward(req, resp);
    }

    //  Reset password
    private void resetPassword(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        String newPassword = req.getParameter("newPassword");
        boolean success = userService.resetPassword(user.getAccountNo(), newPassword);

        HttpSession session = req.getSession();
        if (success) {
            session.setAttribute("message", "Password updated successfully!");
        } else {
            session.setAttribute("error", "Failed to update password.");
        }
        resp.sendRedirect("customer?action=dashboard");
    }

    // Check balance
    private void checkBalance(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        double balance = userService.getBalance(user.getAccountNo());
        req.setAttribute("balance", balance);
        req.getRequestDispatcher("/WEB-INF/views/checkBalance.jsp").forward(req, resp);
    }

    //  Transactions
    private void viewTransactions(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        List<Transaction> txns = transactionService.getTransactionsByAccount(user.getAccountNo());
        req.setAttribute("transactions", txns);
        req.getRequestDispatcher("/WEB-INF/views/viewTransactions.jsp").forward(req, resp);
    }

    //  Passbook with date filter
    private void viewPassbook(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        User user = getLoggedInUser(req, resp);
        if (user == null) return;

        String startDateStr = req.getParameter("startDate");
        String endDateStr = req.getParameter("endDate");

        List<Transaction> txns;
        if (startDateStr != null && endDateStr != null && !startDateStr.isEmpty() && !endDateStr.isEmpty()) {
            // Convert Strings from JSP form into SQL Timestamps
            Timestamp start = Timestamp.valueOf(startDateStr + " 00:00:00");
            Timestamp end = Timestamp.valueOf(endDateStr + " 23:59:59");
            txns = transactionService.getTransactionsByDateRange(user.getAccountNo(), start, end);
        } else {
            txns = transactionService.getTransactionsByAccount(user.getAccountNo());
        }
        double currentBalance = userService.getBalance(user.getAccountNo());
        req.setAttribute("currentBalance", currentBalance);
        req.setAttribute("transactions", txns);
        req.getRequestDispatcher("/WEB-INF/views/passbook.jsp").forward(req, resp);
    }

    //  get logged-in user
    private User getLoggedInUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return null;
        }
        return (User) session.getAttribute("user");
    }
}

