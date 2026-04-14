package servlet;

import Javabean.User;
import dao.UserDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class Register extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    public void init() {
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 设置请求和响应的编码格式
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        // 2. 获取请求的参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String userSex = request.getParameter("userSex");
        String userAge = request.getParameter("userAge");
        String usertel = request.getParameter("usertel");
        String userdata = request.getParameter("userdata");
        String userbasixinfo = request.getParameter("userbasixinfo");
        // ... 获取其他参数
        String accept = request.getParameter("accept");

        // 3. 创建用户对象
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(password);
        newUser.setUserSex(userSex);
        newUser.setUserAge(userAge);
        newUser.setUsertel(usertel);
        newUser.setUserdata(userdata);
        newUser.setUserbasixinfo(userbasixinfo);

        // 4. 注册用户
        try {
            int result = userDao.register(newUser);
            if (result > 0) {
                // 注册成功，重定向到登录页面
                response.sendRedirect("index.html");
            } else {
                // 注册失败，传入错误信息并跳转页面
                response.sendRedirect("registration_failed.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            // 注册失败，传入错误信息并跳转页面
            response.sendRedirect("registration_failed.jsp");
        }
    }
}
