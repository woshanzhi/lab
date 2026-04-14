<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         import="java.sql.*"
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>test jdbc</title>
</head>
<body>
<%
    //不用动，默认就是这么写的
    String driverName = "com.mysql.cj.jdbc.Driver";
    //本地连接
    String dbURL = "jdbc:mysql://localhost:3306/test?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Shanghai"; //mysql为数据库名

    String userName = "root";
    //自己数据库的密码
    String userPwd = "yyc040106";

    try {
        Class.forName(driverName);
        Connection con = DriverManager.getConnection(dbURL, userName, userPwd);
        out.println("连接数据库成功");

    } catch (Exception e) {
        e.printStackTrace();
        out.print("连接失败");
    }
%>
</body>
</html>
