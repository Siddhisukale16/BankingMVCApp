<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Profile</title>
    <style>
        body { font-family: "Segoe UI", Tahoma, sans-serif; background: #f4f6f9; }
        .profile-box {
            max-width: 600px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        h2 { margin-bottom: 20px; color: #2c3e50; }
        p { margin: 10px 0; font-size: 16px; }
        .btn {
            display: inline-block;
            margin-top: 20px;
            background: #3498db;
            color: white;
            padding: 10px 16px;
            border-radius: 6px;
            text-decoration: none;
        }
        .btn:hover { background: #2980b9; }
    </style>
</head>
<body>
<div class="profile-box">
    <h2>My Profile</h2>
    <p><b>Account No:</b> ${user.accountNo}</p>
    <p><b>Username:</b> ${user.username}</p>
    <p><b>Role:</b> ${user.role}</p>
    <a href="customer?action=dashboard" class="btn">Back to Dashboard</a>
</div>
</body>
</html>
