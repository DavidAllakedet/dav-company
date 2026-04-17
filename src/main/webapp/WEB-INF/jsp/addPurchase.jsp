<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Purchase</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>Add Purchase</h2>
        
        <c:if test="${error != null}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        
        <form method="post" action="${pageContext.request.contextPath}/purchases">
            <div class="mb-3">
                <label class="form-label">Product:</label>
                <select name="productRef" class="form-select" required>
                    <option value="">Select a product</option>
                    <c:forEach var="product" items="${products}">
                        <option value="${product.ref}">${product.name} (${product.ref}) - Stock: ${product.stock}</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Quantity:</label>
                <input type="number" step="0.01" name="quantity" class="form-control" required/>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Date:</label>
                <input type="date" name="dateP" class="form-control" value="<%= java.time.LocalDate.now() %>"/>
            </div>
            
            <button type="submit" class="btn btn-primary">Save</button>
            <a href="${pageContext.request.contextPath}/purchases" class="btn btn-secondary">Cancel</a>
        </form>
    </div>
</body>
</html>