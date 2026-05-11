<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>发生错误</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            padding: 20px;
            border: 1px solid #f00;
            color: #333;
            background-color: #f9f9f9;
        }
        h1 {
            color: #f00;
        }
    </style>
</head>
<body>
<h1>错误发生</h1>
<p>抱歉，您所请求的资源无法访问。</p>

<%
    // 获取错误信息
    Exception exception = (Exception) request.getAttribute("javax.servlet.error.exception");
    if (exception != null) {
%>
<p>详细错误信息：</p>
<pre><%= exception.getMessage() %></pre>
<% } %>

<p>返回<a href="index.jsp">主页</a>或按 F5 刷新页面。</p>
</body>
</html>
