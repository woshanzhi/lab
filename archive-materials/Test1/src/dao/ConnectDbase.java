package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConnectDbase {

    private static String driver = "com.mysql.cj.jdbc.Driver";
    private static String url = "jdbc:mysql://localhost:3306/web?&useSSL=false&serverTimezone=Asia/Shanghai";
    private static String user = "root";
    private static String psw = "yyc040106";

    static {
        try {
            // 1.加载数据库驱动
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getCon() {
        Connection con = null;
        try {
            // 2.获取数据库连接
            con = DriverManager.getConnection(url, user, psw);
            System.out.println("连接数据库成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.print("连接失败");
        }
        return con;
    }

    public static void close(AutoCloseable... resources) {
        // 关闭资源
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
