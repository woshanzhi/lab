package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import dao.UserDao;
import bean.User;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("Login-doGet...");
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 设置请求和响应的编码格式，以及响应的格式
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        // 2. 获取请求的参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        System.out.println(username);
        System.out.println(password);

        // 3. 执行业务处理
        UserDao userDao = new UserDao();
        User login = userDao.login(username, password);

        // 4. 判断登陆信息是否为空
        if (login != null) {
            // 登录成功，设置欢迎消息
            String welcomeMessage = "欢迎您回来，" + login.getUsername() + "！";

            // 将欢迎消息存储在 request 属性中，以便在成功登录界面显示
            request.setAttribute("welcome_msg", welcomeMessage);

            // 重定向到成功登录界面
            request.getRequestDispatcher("success.jsp").forward(request, response);
        } else {
            // 登录失败，传入错误信息并跳转页面
            request.setAttribute("error_msg", "登录失败！请重新输入账号或密码！");
            request.getRequestDispatcher("frontend.jsp").forward(request, response);
        }
    }
}
