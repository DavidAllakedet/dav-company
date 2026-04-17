<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Product</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>Add/Edit Product</h2>
        
        <c:if test="${error != null}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        
        <form method="post" action="${pageContext.request.contextPath}/products">
            <input type="hidden" name="action" value="create"/>
            
            <div class="mb-3">
                <label class="form-label">Reference:</label>
                <input type="text" name="ref" class="form-control" required/>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Name:</label>
                <input type="text" name="name" class="form-control" required/>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Stock:</label>
                <input type="number" step="0.01" name="stock" class="form-control" required/>
            </div>
            
            <button type="submit" class="btn btn-primary">Save</button>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Cancel</a>
        </form>
    </div>
</body>
</html>