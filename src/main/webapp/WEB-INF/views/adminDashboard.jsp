<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container mt-4">

    <h2>Welcome, ${user.username} !</h2>
 <nav>
        <a href="auth?action=logout">Logout</a>
    </nav>
    <div class="row mt-4">
        <!-- Add User -->
        <div class="col-md-4">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Add Customer</h5>
                    <p class="card-text">Register a new customer account.</p>
                    <a href="admin?action=showAddUser" class="btn btn-primary">Add User</a>
                </div>
            </div>
        </div>

        <!-- Manage Customers -->
        <div class="col-md-4">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Manage Customers</h5>
                    <p class="card-text">View, edit, or delete existing customers.</p>
                    <a href="admin?action=viewAllUsers" class="btn btn-warning">Manage Customers</a>
                </div>
            </div>
        </div>

        <!-- View Transactions -->
        <div class="col-md-4">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">View Transactions</h5>
                    <p class="card-text">Check all customer transactions.</p>
                    <a href="admin?action=viewAllTransactions" class="btn btn-success">View Transactions</a>
                    
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
