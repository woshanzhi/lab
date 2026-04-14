package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import bean.User;
import utils.JDBCutils;

public class UserDao {

    public User login(String username, String password) {
        User login = null;
        String sql = "SELECT * FROM user WHERE username=? AND password=?";

        try (Connection con = JDBCutils.getCon();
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
                    login.setUid(rs.getInt("uid"));
                    login.setUsername(rs.getString("username"));
                    login.setPassword(rs.getString("password"));
                    login.setPhone(rs.getString("phone"));
                    login.setSex(rs.getString("sex"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return login;
    }

    public int register(User user) {
        int row = 0;
        String sql = "INSERT INTO user(username, password, phone, sex) VALUES(?, ?, ?, ?)";

        try (Connection con = JDBCutils.getCon();
             PreparedStatement pstm = con.prepareStatement(sql)) {

            // 4.传参
            pstm.setString(1, user.getUsername());
            pstm.setString(2, user.getPassword());
            pstm.setString(3, user.getPhone());
            pstm.setString(4, user.getSex());

            // 5.执行更新（增删改）
            row = pstm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return row;
    }
}
