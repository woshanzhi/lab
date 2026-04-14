package servlet;

import bean.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.JDBCutils;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/QueryUserServlet")
public class QueryUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");

        User user = queryUserByUsername(username);

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<div style=\"text-align: center;\">");

        if (user != null) {
            response.getWriter().println("<h2>用户信息</h2>");
            response.getWriter().println("<p>用户ID: " + user.getUid() + "</p>");
            response.getWriter().println("<p>用户名: " + user.getUsername() + "</p>");
            response.getWriter().println("<p>电话: " + user.getPhone() + "</p>");
            response.getWriter().println("<p>性别: " + user.getSex() + "</p>");
        } else {
            response.getWriter().println("<h2>未找到用户</h2>");
        }

        response.getWriter().println("<a href=\"frontend.jsp\">回到登录页</a>");
        response.getWriter().println("</div>");
    }

    private User queryUserByUsername(String username) {
        User user = null;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = JDBCutils.getCon();
            String sql = "SELECT * FROM user WHERE username = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUid(rs.getInt("uid"));
                user.setUsername(rs.getString("username"));
                user.setPhone(rs.getString("phone"));
                user.setSex(rs.getString("sex"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCutils.close(rs, ps, con);
        }

        return user;
    }
}
