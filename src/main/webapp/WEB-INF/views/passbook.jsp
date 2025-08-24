<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Passbook</title>
    <style>
        body { font-family: "Segoe UI", Tahoma, sans-serif; background: #f4f6f9; }
        .box {
            max-width: 950px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        h2 { color: #2c3e50; margin-bottom: 20px; }
        form { margin-bottom: 20px; }
        input[type=date] {
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
        .btn { background: #3498db; color: white; padding: 8px 14px; border: none; border-radius: 6px; cursor: pointer; }
        .btn:hover { background: #2980b9; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        table th, table td { border-bottom: 1px solid #ddd; padding: 10px; text-align: center; }
        table th { background: #3498db; color: white; }
        tr:hover { background: #f1f1f1; }
        .footer { margin-top: 20px; }
    </style>
</head>
<body>
<div class="box">
    <h2>Passbook</h2>
    <form action="customer" method="get">
        <input type="hidden" name="action" value="viewPassbook">
        From: <input type="date" name="startDate" required>
        To: <input type="date" name="endDate" required>
        <button type="submit" class="btn">Filter</button>
    </form>

    <c:if test="${empty transactions}">
        <p>No transactions in this range.</p>
    </c:if>

    <c:if test="${not empty transactions}">
        <%-- Start running balance from current user balance (set by controller) --%>
        <c:set var="runningBalance" value="${currentBalance}" />

        <table>
            <tr>
                <th>ID</th>
                <th>From</th>
                <th>To</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Date</th>
                <th>Balance</th>
            </tr>

            <%-- Loop transactions in DESC order --%>
            <c:forEach var="txn" items="${transactions}">
                <tr>
                    <td>${txn.txnId}</td>
                    <td>${txn.fromAccount}</td>
                    <td>${txn.toAccount}</td>
                    <td>${txn.type}</td>
                    <td>₹ ${txn.amount}</td>
                    <td>${txn.txnDate}</td>
                    <td>₹ ${runningBalance}</td>
                </tr>

                <%-- Adjust balance for next row (reverse direction since DESC order) --%>
                <c:choose>
                    <c:when test="${txn.type eq 'CREDIT'}">
                        <c:set var="runningBalance" value="${runningBalance - txn.amount}" />
                    </c:when>
                    <c:otherwise>
                        <c:set var="runningBalance" value="${runningBalance + txn.amount}" />
                    </c:otherwise>
                </c:choose>
            </c:forEach>
        </table>
    </c:if>

    <div class="footer">
        <a href="customer?action=dashboard" class="btn">Back to Dashboard</a>
    </div>
</div>
</body>
</html>
