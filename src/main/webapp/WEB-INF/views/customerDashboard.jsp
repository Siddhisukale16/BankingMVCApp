<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Dashboard</title>
    <style>
        body {
            font-family: "Segoe UI", Tahoma, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 0;
        }
        header {
            background: #2c3e50;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        header h2 { margin: 0; }
        nav a {
            color: white;
            margin-left: 20px;
            text-decoration: none;
            font-weight: 500;
        }
        nav a:hover { text-decoration: underline; }
        .container {
            max-width: 1100px;
            margin: 30px auto;
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 25px;
        }
        .card {
            background: white;
            border-radius: 12px;
            padding: 25px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            transition: transform 0.2s;
            text-align: center;
        }
        .card:hover { transform: translateY(-5px); }
        .card h3 { margin-bottom: 15px; color: #2c3e50; }
        .btn {
            display: inline-block;
            background: #3498db;
            color: white;
            padding: 10px 18px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: 500;
        }
        .btn:hover { background: #2980b9; }
        form input[type="number"], form input[type="text"] {
            width: 80%;
            padding: 8px;
            margin: 8px 0;
            border: 1px solid #bdc3c7;
            border-radius: 6px;
        }
        form button {
            background: #27ae60;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
        }
        form button:hover { background: #1e8449; }
        .balance {
            font-size: 22px;
            font-weight: bold;
            color: #27ae60;
        }
        .error { color: red; margin-top: 10px; }
        .success { color: green; margin-top: 10px; }
    </style>
</head>
<body>
<header>
    <h2>Welcome, ${user.username}</h2>
    <nav>
        <a href="auth?action=logout">Logout</a>
    </nav>
</header>

<div class="container">

    <!-- Balance -->
    <div class="card">
        <h3>Your Balance</h3>
        <p class="balance">₹ ${user.balance}</p>
    </div>

    <!-- Profile -->
    <div class="card">
        <h3>View Profile</h3>
        <a href="customer?action=viewProfile" class="btn">Open</a>
    </div>

    <!-- Transactions History -->
    <div class="card">
        <h3>View Transactions</h3>
        <a href="customer?action=viewTransactions" class="btn">Show</a>
    </div>

    <!-- Passbook -->
    <div class="card">
        <h3>View Passbook</h3>
        <a href="customer?action=viewPassbook" class="btn">Open</a>
    </div>

    <!-- Deposit -->
    <div class="card">
        <h3>Deposit</h3>
        <form action="transaction?action=deposit" method="post">
            <input type="number" name="amount" step="0.01" placeholder="Enter amount" required>
            <br>
            <button type="submit">Deposit</button>
        </form>
    </div>

    <!-- Withdraw -->
    <div class="card">
        <h3>Withdraw</h3>
        <form action="transaction?action=withdraw" method="post">
            <input type="number" name="amount" step="0.01" placeholder="Enter amount" required>
            <br>
            <button type="submit">Withdraw</button>
        </form>
    </div>

    <!-- Transfer -->
    <div class="card">
        <h3>Transfer</h3>
        <form action="transaction?action=transfer" method="post">
            <input type="text" name="toAccount" placeholder="Recipient Account No." required><br>
            <input type="number" name="amount" step="0.01" placeholder="Enter amount" required><br>
            <button type="submit">Transfer</button>
        </form>
    </div>

</div>

<!-- Messages -->
<c:if test="${not empty error}">
    <p class="error" style="text-align:center">${error}</p>
</c:if>
<c:if test="${not empty message}">
    <p class="success" style="text-align:center">${message}</p>
</c:if>

</body>
</html>
