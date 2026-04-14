package utils.servlets;

import utils.UserDAO;
import utils.beans.User;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password1 = request.getParameter("password1");
        String password2 = request.getParameter("password2");
        String phone = request.getParameter("phone_id");

        if (password1.equals(password2)) {
            try {
                if (userDAO.userExists(username)) {
                    request.setAttribute("message", "用户名已存在！");
                } else {
                    User user = new User(username, email, password1, phone);
                    userDAO.insertUser(user);
                    request.setAttribute("message", "注册成功！");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                request.setAttribute("message", "注册失败！");
            }
        } else {
            request.setAttribute("message", "密码不匹配！");
        }
        request.getRequestDispatcher("/registration.html").forward(request, response);
    }
}
