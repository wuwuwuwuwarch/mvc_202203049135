
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>显示所有用户</title>
</head>
<body>
<h4>所有用户</h4>
<h5 align="right"><a href="insertForm.jsp">添加记录</a></h5>
<table border="1">
    <tr>
        <td>id</td>
        <td>username</td>
        <td>password</td>
        <td>删除</td>
        <td>编辑</td>
    </tr>
    <c:forEach items="${listUsers}" var="user">
        <tr>
            <td>${user.id}</td>
            <td>${user.username}</td>
            <td>${user.password}</td>
            <td><a href="DeleteByIdServlet?id=${user.id}">删除</a></td>
            <td><a href="QueryUserByIdServlet?id=${user.id}">编辑</a></td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
