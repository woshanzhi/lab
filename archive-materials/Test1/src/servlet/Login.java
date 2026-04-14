package servlet;

import Javabean.User;
import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import static Javabean.User.*;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("Login-doGet...");
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置请求和响应的编码格式
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        // 获取请求参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 执行业务处理
        UserDao userDao = new UserDao();
        User loginUser = userDao.login(username, password);

        if (loginUser != null) {
            // 登录成功，设置欢迎消息
            String welcomeMessage = "欢迎您回来，" + username + "！"; // 使用实际的用户名
            request.setAttribute("welcome_msg", welcomeMessage);

            // 查询所有用户信息并存储在 session 中
            List<User> allUsers = UserDao.getAllUsers();
            HttpSession session = request.getSession();
            session.setAttribute("userList", allUsers);

            // 重定向到成功登录界面
            request.getRequestDispatcher("success.jsp").forward(request, response);
        } else {
            // 登录失败，传入错误信息并跳转页面
            request.setAttribute("error_msg", "登录失败！请重新输入账号或密码！");
            request.getRequestDispatcher("frontend.jsp").forward(request, response);
        }
    }
}
