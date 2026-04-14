<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Javabean.User" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>登录成功</title>
</head>
<body>
<h1>${welcome_msg}</h1>
<hr>
<h2>所有用户信息：</h2>
<table border="1">
    <tr>
        <th>用户名</th>
        <th>密码</th>
        <th>性别</th>
        <th>年龄</th>
        <th>电话</th>
        <th>数据</th>
        <th>基本信息</th>
    </tr>
    <tbody>
    <%
        List<User> userList = (List<User>) session.getAttribute("userList");
        if (userList != null) {
            for (User user : userList) {
    %>
    <tr>
        <td><%= user.getUsername() %></td>
        <td><%= user.getPassword() %></td>
        <td><%= user.getUserSex() %></td>
        <td><%= user.getUserAge() %></td>
        <td><%= user.getUsertel() %></td>
        <td><%= user.getUserdata() %></td>
        <td><%= user.getUserbasixinfo() %></td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td colspan="6">No users found.</td>
    </tr>
    <%
        }
    %>
    </tbody>
</table>
</body>
</html>


