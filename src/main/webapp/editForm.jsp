<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="pojo.User" %>
<%@ page import="dao.UserDAO" %><%
    int userId = Integer.parseInt(request.getParameter("id")); // 获取用户ID
    UserDAO userDAO = new UserDAO();
    User user = userDAO.queryUserById(userId); // 查询用户对象
%>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑用户</title>
</head>
<body>
<h1>编辑用户</h1>
<form method="post" action="UpdateUserServlet"> <!-- 提交到更新的Servlet -->
    <input type="hidden" name="id" value="<%= user.getId() %>"/> <!-- 隐藏字段保留用户ID -->
    <label>Username: <input type="text" name="username" value="<%= user.getUsername() %>"/></label><br/>
    <label>Password: <input type="password" name="password" value="<%= user.getPassword() %>"/></label><br/>
    <input type="submit" value="更新用户"/>
</form>
</body>
</html>
