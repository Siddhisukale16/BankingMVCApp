<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Transactions</title>
    <style>
        body { font-family: "Segoe UI", Tahoma, sans-serif; background: #f4f6f9; }
        .box {
            max-width: 900px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        h2 { color: #2c3e50; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; }
        table th, table td {
            border-bottom: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }
        table th { background: #3498db; color: white; }
        tr:hover { background: #f1f1f1; }
        .btn { margin-top: 20px; display: inline-block; background: #3498db; color: white; padding: 10px 16px; border-radius: 6px; text-decoration: none; }
        .btn:hover { background: #2980b9; }

        .credit { color: green; font-weight: bold; }
        .debit { color: red; font-weight: bold; }
    </style>
</head>
<body>
<div class="box">
    <h2>Transaction History</h2>
    <c:if test="${empty transactions}">
        <p>No transactions found.</p>
    </c:if>
    <c:if test="${not empty transactions}">
        <table>
            <tr>
                <th>ID</th>
                <th>From</th>
                <th>To</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Date</th>
            </tr>
            <c:forEach var="txn" items="${transactions}">
                <tr>
                    <td>${txn.txnId}</td>
                    <td>${txn.fromAccount}</td>
                    <td>${txn.toAccount}</td>
                    <td>${txn.type}</td>
                    <td class="${txn.type eq 'CREDIT' ? 'credit' : 'debit'}">₹ ${txn.amount}</td>
                    <td>${txn.txnDate}</td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
    <c:choose>
    <c:when test="${user.role == 'ADMIN'}">
        <a href="admin?action=dashboard" class="btn btn-primary">Back to Dashboard</a>
    </c:when>
    <c:otherwise>
        <a href="customer?action=dashboard" class="btn btn-primary">Back to Dashboard</a>
    </c:otherwise>
</c:choose>

</div>
</body>
</html>

