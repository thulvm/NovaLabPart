<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Home - Nova LAB</title><link rel="stylesheet" href="css/style.css"></head>
<body>
<%@include file="header.jspf"%>
<div class="card">
    <h2>Welcome, ${sessionScope.LOGIN_USER.fullName}</h2>
    <p class="muted">Modules you can use appear in the menu. A module joins the menu through its own file in WEB-INF/modules.</p>
</div>
</div>
</body></html>
