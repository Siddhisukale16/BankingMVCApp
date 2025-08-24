package com.aurionpro.controller;

import com.aurionpro.model.User;
import com.aurionpro.model.Transaction;
import com.aurionpro.service.UserService;
import com.aurionpro.service.PasswordUtil;
import com.aurionpro.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin")
public class AdminController extends HttpServlet {

	private UserService userService;
	private TransactionService transactionService;

	@Override
	public void init() throws ServletException {
		try {
			userService = new UserService();
			transactionService = new TransactionService();
		} catch (SQLException e) {
			throw new ServletException("Error initializing services", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String action = req.getParameter("action");
		if (action == null || action.isBlank()) {
			req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
			return;
		}

		HttpSession session = req.getSession(false);
		User current = (session != null) ? (User) session.getAttribute("user") : null;
		if (current == null || !"ADMIN".equalsIgnoreCase(current.getRole())) {
			req.setAttribute("error", "Please login as admin.");
			req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
			return;
		}

		try {
			switch (action) {
			case "dashboard":
			    req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
			    break;

			 case "showAddUser":
		            req.getRequestDispatcher("/WEB-INF/views/addUser.jsp").forward(req, resp);
		            break;
			case "addUser":
				addUser(req, resp);
				break;
			case "updateUser":
				updateUser(req, resp);
				break;
			case "deleteUser":
				deleteUser(req, resp);
				break;
			case "viewUser":
				viewUser(req, resp);
				break;
			case "viewAllUsers":
				viewAllUsers(req, resp);
				break;
			case "viewAllTransactions":
				viewTransactions(req, resp);
				break;
			default:
				req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
			}
		} catch (Exception e) {
			e.printStackTrace();
			req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
		}
	}

	//  Add a new user
	private void addUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	    User user = new User();
	    user.setUsername(req.getParameter("username"));

	    //  Hash password before saving
	    String rawPassword = req.getParameter("password");
	    String hashedPassword = PasswordUtil.hashPassword(rawPassword);
	    user.setPassword(hashedPassword);

	    user.setRole(req.getParameter("role"));
	    user.setBalance(Double.parseDouble(req.getParameter("balance")));

	    boolean success = userService.addUser(user);

	    if (success) {
	        req.setAttribute("message", "User added successfully!");
	    } else {
	        req.setAttribute("error", "Failed to add user.");
	    }
	    req.getRequestDispatcher("/WEB-INF/views/addUser.jsp").forward(req, resp);
	}

	//  Update existing user
	private void updateUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	    long accountNo = Long.parseLong(req.getParameter("accountNo"));

	    // Fetch existing user first
	    User existing = userService.getUserByAccountNo(accountNo);
	    if (existing == null) {
	        req.setAttribute("error", "User not found.");
	        req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
	        return;
	    }

	    // Update fields
	    existing.setUsername(req.getParameter("username"));
	    existing.setRole(req.getParameter("role"));
	    existing.setBalance(Double.parseDouble(req.getParameter("balance")));

	    // Handle password: only update if a new one is provided
	    String newPassword = req.getParameter("password");
	    if (newPassword != null && !newPassword.isBlank()) {
	        existing.setPassword(PasswordUtil.hashPassword(newPassword)); 
	    }

	    boolean success = userService.updateUser(existing);

	    if (success) {
	        req.setAttribute("message", "User updated successfully!");
	    } else {
	        req.setAttribute("error", "Failed to update user.");
	    }
	    req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
	}
	//  Delete user
	private void deleteUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		long accountNo = Long.parseLong(req.getParameter("accountNo"));
		boolean success = userService.deleteUser(accountNo);

		if (success) {
			req.setAttribute("message", "User deleted successfully!");
		} else {
			req.setAttribute("error", "Failed to delete user.");
		}
		req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
	}

	// View single user
	private void viewUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		long accountNo = Long.parseLong(req.getParameter("accountNo"));
		User user = userService.getUserByAccountNo(accountNo);

		if (user != null) {
			req.setAttribute("user", user);
			req.getRequestDispatcher("/WEB-INF/views/viewUser.jsp").forward(req, resp);
		} else {
			req.setAttribute("error", "User not found.");
			req.getRequestDispatcher("/WEB-INF/views/adminDashboard.jsp").forward(req, resp);
		}
	}

	// View all users
	private void viewAllUsers(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		List<User> users = userService.getAllUsers();
		req.setAttribute("users", users);
		req.getRequestDispatcher("/WEB-INF/views/viewAllUsers.jsp").forward(req, resp);
	}

	// View all transactions
	private void viewTransactions(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		List<Transaction> txns = transactionService.getAllTransactions();
		req.setAttribute("transactions", txns);
		req.getRequestDispatcher("/WEB-INF/views/viewTransactions.jsp").forward(req, resp);
	}
	
}
