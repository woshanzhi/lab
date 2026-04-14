<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>成功页</title>
</head>
<body>
<div style="text-align: center;">
    <h1>${welcome_msg}</h1>
    <form action="QueryUserServlet" method="post">
        <label for="username">用户名:</label>
        <input type="text" id="username" name="username">
        <button type="submit">查询</button>
    </form>
    <a href="frontend.jsp">回到登录页</a>
</div>
</body>
</html>
