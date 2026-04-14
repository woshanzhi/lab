/*package dao;

import Javabean.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    // 实现register方法
    @Override
    public int register(User user) throws Exception {
        int row = 0;
        String sql = "INSERT INTO user(username, password,userSex,userAge,usertel,userdata,userbasixinfo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConnectDbase.getCon();
             PreparedStatement pstm = con.prepareStatement(sql)) {

            pstm.setString(1, user.getUsername());
            pstm.setString(2, user.getPassword());
            pstm.setString(3, user.getUserSex());
            pstm.setString(4, user.getUserAge());
            pstm.setString(5, user.getUsertel());
            pstm.setString(6, user.getUserdata());
            pstm.setString(7, user.getUserbasixinfo());

            //更新
            row = pstmt.executeUpdate();
        }catch (SQLException e) {
            throw new Exception("注册失败：" + e.getMessage(), e);
        }
        return row;
    }

    @Override
    public User getUserById(String username) throws Exception {
        return null;
    }

    @Override
    public User getUserByUsername(String username) throws Exception {
        return null;
    }

    @Override
    public void updateUser(User user) throws Exception {

    }

    @Override
    public void deleteUser(String username) throws Exception {

    }

    @Override
    public List<User> getAllUsers() throws Exception {
        return null;
    }

    // 实现其他方法...
}*/
