<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit User</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 40%;
            margin: 60px auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }
        label {
            font-weight: bold;
            display: block;
            margin: 10px 0 5px;
        }
        input, select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 8px;
            margin-bottom: 15px;
        }
        .btn {
            width: 100%;
            background: #007bff;
            color: #fff;
            padding: 12px;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
        }
        .btn:hover {
            background: #0056b3;
        }
        .back-link {
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
            color: #007bff;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Edit User</h2>

    <form action="admin" method="post">
        <input type="hidden" name="action" value="updateUser">

        <label for="accountNo">Account Number</label>
        <input type="text" id="accountNo" name="accountNo" value="${user.accountNo}" readonly>

        <label for="username">Username</label>
        <input type="text" id="username" name="username" value="${user.username}" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" value="${user.password}" required>

        <label for="role">Role</label>
        <select id="role" name="role" required>
            <option value="customer" ${user.role == 'customer' ? 'selected' : ''}>Customer</option>
            <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>Admin</option>
        </select>

        <label for="balance">Balance</label>
        <input type="number" step="0.01" id="balance" name="balance" value="${user.balance}" required>

        <button type="submit" class="btn">Update User</button>
    </form>

    <a href="adminDashboard.jsp" class="back-link"> Back to Dashboard</a>
</div>
</body>
</html>
