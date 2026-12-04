<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login - Nova LAB</title><link rel="stylesheet" href="css/style.css"></head>
<body>
<div class="card login">
    <h2>Nova LAB</h2>
    <c:if test="${not empty ERROR}"><div class="error">${ERROR}</div></c:if>
    <form action="MainController" method="POST">
        <label>User ID</label><input type="text" name="txtUserId" required>
        <label>Password</label><input type="password" name="txtPassword" required>
        <p><button type="submit" name="action" value="Login">Login</button></p>
    </form>
</div>
</body></html>
