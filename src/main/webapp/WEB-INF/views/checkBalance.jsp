<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Check Balance</title>
    <style>
        body { font-family: "Segoe UI", Tahoma, sans-serif; background: #f4f6f9; }
        .box {
            max-width: 500px;
            margin: 80px auto;
            background: white;
            padding: 40px;
            text-align: center;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        h2 { color: #2c3e50; margin-bottom: 20px; }
        .balance {
            font-size: 24px;
            color: #27ae60;
            margin: 20px 0;
        }
        .btn { background: #3498db; color: white; padding: 10px 16px; border-radius: 6px; text-decoration: none; }
        .btn:hover { background: #2980b9; }
    </style>
</head>
<body>
<div class="box">
    <h2>Your Current Balance</h2>
    <p class="balance">₹ ${balance}</p>
    <a href="customer?action=dashboard" class="btn">Back to Dashboard</a>
</div>
</body>
</html>
