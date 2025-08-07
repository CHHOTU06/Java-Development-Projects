<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="body_bg">
<h4>Login Here</h4>
<c:if test="${not empty successMsg}">
    <h4 style="color: lime">${successMsg}</h4>
</c:if>
<c:if test="${not empty errorMsg}">
    <h4 style="color: red">${errorMsg}</h4>
</c:if>
<form action="loginForm" method="post">
    Email: <input type="email" name="email"><br><br>
    Password: <input type="password" name="password"><br><br>
    <button type="submit">login</button>
</form><br><br>
If not registered..........<a href="regPage" ><br>click here</a>
</body>
</html>