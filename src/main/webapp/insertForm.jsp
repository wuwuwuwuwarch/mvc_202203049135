
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>添加用户</title>
</head>
<body>
<h1>添加新用户</h1>
<form method="post" action="InsertUserServlet"> <!-- 提交到InsertUserServlet -->
    <label for="username">Username:</label>
    <input type="text" name="username" id="username" required/><br/>

    <label for="password">Password:</label>
    <input type="password" name="password" id="password" required/><br/>

    <input type="submit" value="添加用户"/>
</form>
</body>
</html>
