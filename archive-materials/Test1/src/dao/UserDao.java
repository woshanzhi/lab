package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Javabean.User;
import dao.ConnectDbase;

public class UserDao {

    public User login(String username, String password) {
        User login = null;
        String sql = "SELECT * FROM user WHERE username=? AND password=?";

        try (Connection con = ConnectDbase.getCon();
             PreparedStatement pstm = con.prepareStatement(sql)) {

            // 4.传参
            pstm.setString(1, username);
            pstm.setString(2, password);

            // 5.执行查询
            try (ResultSet rs = pstm.executeQuery()) {
                // 6.解析结果集
                if (rs.next()) {
                    login = new User();
                    // 从结果集中获取数据，封装到实体类中
                    login.setUsername(rs.getString("username"));
                    login.setPassword(rs.getString("password"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return login;
    }

    public int register(User newUser) {
        int row = 0;
        String sql = "INSERT INTO user(username, password,userSex,userAge,usertel,userdata,userbasixinfo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        newUser.setUsername(newUser.getUsername());
        newUser.setPassword(newUser.getPassword());
        newUser.setUserSex(newUser.getUserSex());
        newUser.setUserAge(newUser.getUserAge());
        newUser.setUsertel(newUser.getUsertel());
        newUser.setUserdata(newUser.getUserdata());
        newUser.setUserbasixinfo(newUser.getUserbasixinfo());

        try (Connection con = ConnectDbase.getCon();
             PreparedStatement pstm = con.prepareStatement(sql)) {

            // 4.传参
            pstm.setString(1, newUser.getUsername());
            pstm.setString(2, newUser.getPassword());
            pstm.setString(3, newUser.getUserSex());
            pstm.setString(4, newUser.getUserAge());
            pstm.setString(5, newUser.getUsertel());
            pstm.setString(6, newUser.getUserdata());
            pstm.setString(7, newUser.getUserbasixinfo());

            // 5.执行更新（增删改）
            row = pstm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return row;
    }

    // UserDao.java 新增 getAllUsers 方法
    public static List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM user";

        try (Connection con = ConnectDbase.getCon();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password")); // 注意：实际开发中密码应该是加密的
                user.setUserSex(rs.getString("userSex"));
                user.setUserAge(rs.getString("userAge"));
                user.setUsertel(rs.getString("usertel"));
                user.setUserdata(rs.getString("userdata"));
                user.setUserbasixinfo(rs.getString("userbasixinfo"));
                users.add(user);
            }
            System.out.println("查询用户数据成功");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

}
