package utils;

import utils.beans.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    private final String jdbcURL = "jdbc:mysql://localhost:3306/user?useUnicode=ture&characterEncoding=utf-8";
    private final String jdbcUsername = "root"; // 数据库用户名
    private final String jdbcPassword = "yyc040106"; // 数据库密码

    private static final String INSERT_USERS_SQL = "INSERT INTO users (username, email, password, phone) VALUES (?, ?, ?, ?);";
    private static final String SELECT_USER_BY_USERNAME = "SELECT id, username, email, password, phone FROM users WHERE username = ? AND password = ?;";
    private static final String SELECT_USER_BY_USERNAME_ONLY = "SELECT id, username, email, password, phone FROM users WHERE username = ?;";

    public UserDAO() {}

    protected static Connection getConnection() {
        UserDAO a=new UserDAO();
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(a.jdbcURL, a.jdbcUsername, a.jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertUser(User user) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USERS_SQL)) {
            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getPhone());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public User selectUser(String username, String password) {
        User user = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER_BY_USERNAME)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String userUsername = rs.getString("username");
                String userEmail = rs.getString("email");
                String userPassword = rs.getString("password");
                String userPhone = rs.getString("phone");
                user = new User(userUsername, userEmail, userPassword, userPhone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    public boolean userExists(String username) {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER_BY_USERNAME_ONLY)) {
            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
