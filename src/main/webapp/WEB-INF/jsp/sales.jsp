<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sales List</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>Sales Management</h2>
        
        <a href="${pageContext.request.contextPath}/sales?action=add" class="btn btn-primary mb-3">Add Sale</a>
        
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Date</th>
                    <th>Product</th>
                    <th>Quantity</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="sale" items="${sales}">
                    <tr>
                        <td>${sale.id}</td>
                        <td><fmt:formatDate value="${sale.dateP}" pattern="yyyy-MM-dd"/></td>
                        <td>${sale.productName} (${sale.productRef})</td>
                        <td>${sale.quantity}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <a href="${pageContext.request.contextPath}/welcome" class="btn btn-secondary">Back to Home</a>
    </div>
</body>
</html>