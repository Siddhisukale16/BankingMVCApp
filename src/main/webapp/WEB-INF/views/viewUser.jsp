<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>View / Edit User</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-dark text-white">
            <h3 class="mb-0"> View / Edit User</h3>
        </div>
        <div class="card-body">

            <!-- ✅ Messages -->
            <c:if test="${not empty message}">
                <div class="alert alert-success">${message}</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <!-- ✅ User Form -->
            <form action="admin?action=updateUser" method="post" class="needs-validation" novalidate>
                <input type="hidden" name="accountNo" value="${user.accountNo}"/>

                <div class="mb-3">
                    <label class="form-label">Account Number</label>
                    <input type="text" class="form-control" value="${user.accountNo}" disabled>
                </div>

                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" name="username" class="form-control" value="${user.username}" required>
                    <div class="invalid-feedback">Please enter a username.</div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Role</label>
                    <select name="role" class="form-select" required>
                        <option value="CUSTOMER" ${user.role == 'CUSTOMER' ? 'selected' : ''}>Customer</option>
                        <option value="ADMIN" ${user.role == 'ADMIN' ? 'selected' : ''}>Admin</option>
                    </select>
                    <div class="invalid-feedback">Please select a role.</div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Balance</label>
                    <input type="number" name="balance" step="0.01" class="form-control" value="${user.balance}" required>
                    <div class="invalid-feedback">Please enter a valid balance.</div>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="admin?action=viewAllUsers" class="btn btn-secondary">⬅ Back</a>
                    <button type="submit" class="btn btn-primary"> Save Changes</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
    (function () {
        'use strict'
        const forms = document.querySelectorAll('.needs-validation')
        Array.from(forms).forEach(function (form) {
            form.addEventListener('submit', function (event) {
                if (!form.checkValidity()) {
                    event.preventDefault()
                    event.stopPropagation()
                }
                form.classList.add('was-validated')
            }, false)
        })
    })()
</script>
</body>
</html>

