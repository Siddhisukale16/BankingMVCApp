<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Users</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-dark text-white">
            <h3 class="mb-0">All Users</h3>
        </div>
        <div class="card-body">

            <c:if test="${not empty message}">
                <div class="alert alert-success">${message}</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <c:if test="${not empty users}">
                <div class="table-responsive">
                    <table class="table table-hover align-middle">
                        <thead class="table-dark text-center">
                            <tr>
                                <th>Account No</th>
                                <th>Username</th>
                                <th>Role</th>
                                <th>Balance</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody class="text-center">
                            <c:forEach var="u" items="${users}">
                                <tr>
                                    <td>${u.accountNo}</td>
                                    <td class="fw-semibold">${u.username}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${u.role eq 'ADMIN'}">
                                                <span class="badge bg-primary">ADMIN</span>
                                            </c:when>
                                            <c:when test="${u.role eq 'CUSTOMER'}">
                                                <span class="badge bg-success">CUSTOMER</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary">${u.role}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${u.balance >= 0}">
                                                <span class="text-success fw-bold">Rs.${u.balance}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-danger fw-bold">Rs.${u.balance}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <a href="admin?action=viewUser&accountNo=${u.accountNo}" 
                                           class="btn btn-sm btn-info me-1"> Edit</a>
                                        <a href="admin?action=deleteUser&accountNo=${u.accountNo}" 
                                           class="btn btn-sm btn-danger"
                                           onclick="return confirm('Are you sure you want to delete this user?');"> Delete</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>

            <c:if test="${empty users}">
                <div class="alert alert-warning">No users found.</div>
            </c:if>

            <div class="text-end mt-3">
                <a href="admin" class="btn btn-secondary"> Back to Dashboard</a>
            </div>
        </div>
    </div>
</div>
</body>
</html>
