<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reset Password</title>
    <style>
        body { font-family: "Segoe UI", Tahoma, sans-serif; background: #f4f6f9; }
        .box {
            max-width: 450px;
            margin: 80px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        h2 { color: #2c3e50; margin-bottom: 20px; text-align: center; }
        form { display: flex; flex-direction: column; }
        input[type=password] {
            padding: 12px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
        .btn {
            background: #3498db;
            color: white;
            padding: 12px;
            border: none;
            border-radius: 6px;
            margin-top: 10px;
            cursor: pointer;
        }
        .btn:hover { background: #2980b9; }
        .error { color: red; margin-top: 10px; text-align: center; }
    </style>
</head>
<body>
<div class="box">
    <h2>Reset Your Password</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="resetPassword">
        <input type="hidden" name="username" value="${user.username}">
        
        <label>New Password:</label>
        <input type="password" name="newPassword" required>
        
        <label>Confirm Password:</label>
        <input type="password" name="confirmPassword" required>
        
        <button type="submit" class="btn">Update Password</button>
    </form>
    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>
</div>
</body>
</html>
