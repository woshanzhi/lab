package servlet;

import bean.User;
import utils.JDBCutils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/RetrievePasswordServlet")
public class RetrievePasswordServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        User user = getUserByNameAndPhone(name, phone);

        if (user != null) {
            out.println("<html><body>");
            out.println("<h2>" + user.getUsername() + "，您的密码是: " + user.getPassword() + "</h2>");
            out.println("<a href='frontend.jsp'>返回</a>");
            out.println("</body></html>");
        } else {
            out.println("<html><body>");
            out.println("<h2>手机号或姓名未找到，请重试。</h2>");
            out.println("<a href='frontend.jsp'>返回</a>");
            out.println("</body></html>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    private User getUserByNameAndPhone(String name, String phone) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        User user = null;

        try {
            con = JDBCutils.getCon();
            String sql = "SELECT * FROM user WHERE username = ? AND phone = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUid(rs.getInt("uid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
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
