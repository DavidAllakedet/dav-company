<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Products List</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>Products Management</h2>
        
        <a href="${pageContext.request.contextPath}/products?action=add" class="btn btn-primary mb-3">Add Product</a>
        
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Reference</th>
                    <th>Name</th>
                    <th>Stock</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${products}">
                    <tr>
                        <td>${product.ref}</td>
                        <td>${product.name}</td>
                        <td>${product.stock}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/products?action=edit&ref=${product.ref}" 
                               class="btn btn-sm btn-warning">Edit</a>
                            <a href="${pageContext.request.contextPath}/products?action=delete&ref=${product.ref}" 
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('Are you sure?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <a href="${pageContext.request.contextPath}/welcome" class="btn btn-secondary">Back to Home</a>
    </div>
</body>
</html>