package com.aurionpro.controller;

import com.aurionpro.model.User;
import com.aurionpro.service.UserService;
import com.aurionpro.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/transaction")
public class TransactionController extends HttpServlet {

    private UserService userService;
    private TransactionService transactionService;

    @Override
    public void init() throws ServletException {
        try {
            userService = new UserService();
            transactionService = new TransactionService();
        } catch (SQLException e) {
            throw new ServletException("Error initializing TransactionController", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp); 
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            switch (action) {
                case "deposit":
                    deposit(req, resp);
                    break;
                case "withdraw":
                    withdraw(req, resp);
                    break;
                case "transfer":
                    transfer(req, resp);
                    break;
                default:
                    req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    //  Deposit money
    private void deposit(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            req.setAttribute("error", "Session expired. Please login again.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        User loggedIn = (User) session.getAttribute("user");
        double amount = Double.parseDouble(req.getParameter("amount"));
        boolean success = transactionService.deposit(loggedIn.getAccountNo(), amount);

        if (success) {
            req.setAttribute("message", "Deposit successful!");
        } else {
            req.setAttribute("error", "Deposit failed.");
        }
        req.getRequestDispatcher("/WEB-INF/views/customerDashboard.jsp").forward(req, resp);
    }

    // Withdraw money
    private void withdraw(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            req.setAttribute("error", "Session expired. Please login again.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        User loggedIn = (User) session.getAttribute("user");
        double amount = Double.parseDouble(req.getParameter("amount"));
        boolean success = transactionService.withdraw(loggedIn.getAccountNo(), amount);

        if (success) {
            req.setAttribute("message", "Withdrawal successful!");
        } else {
            req.setAttribute("error", "Insufficient balance or failed transaction.");
        }
        req.getRequestDispatcher("/WEB-INF/views/customerDashboard.jsp").forward(req, resp);
    }

    // Transfer money
    private void transfer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            req.setAttribute("error", "Session expired. Please login again.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        User loggedIn = (User) session.getAttribute("user");
        long toAccount = Long.parseLong(req.getParameter("toAccount"));
        double amount = Double.parseDouble(req.getParameter("amount"));

        boolean success = transactionService.transfer(loggedIn.getAccountNo(), toAccount, amount);

        if (success) {
            req.setAttribute("message", "Transfer successful!");
        } else {
            req.setAttribute("error", "Transfer failed. Check balance or account number.");
        }
        req.getRequestDispatcher("/WEB-INF/views/customerDashboard.jsp").forward(req, resp);
    }
}
