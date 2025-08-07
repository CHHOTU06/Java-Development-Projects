<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register and Login Page</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="body_bg">
<h4>Register Here</h4>
<c:if test="${not empty successMsg}">
    <h4 style="color: lime">${successMsg}</h4>
</c:if>
<c:if test="${not empty errorMsg}">
    <h4 style="color: red">${errorMsg}</h4>
</c:if>
<form action="regForm" method="post">
    Name: <input type="text" name="name"><br><br>
    Email: <input type="email" name="email"><br><br>
    Password: <input type="password" name="password"><br><br>
    Phone No.: <input type="number" name="phoneno"><br><br>
    <button type="submit">Register</button>
</form><br><br>
    If already registered..........<a href="loginPage" ><br>click here</a>
</body>
</html>