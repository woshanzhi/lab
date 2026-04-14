/*import dao.UserDaoImpl;
import Javabean.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 从请求中获取参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String userSex = request.getParameter("userSex");
        String userAge = request.getParameter("userAge");
        String usertel = request.getParameter("usertel");
        String userdata = request.getParameter("userdata");
        String userbasixinfo = request.getParameter("userbasixinfo");
        // ... 获取其他参数
        String accept = request.getParameter("accept");

        // 验证用户输入和同意条款
        if (accept == null || !"yes".equals(accept)) {
            // 用户未同意条款，重定向到错误页面或重新显示表单
            request.setAttribute("error", "请同意用户使用协议");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // 创建User对象并设置属性
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);// 实际开发中应该加密密码
        user.setUserSex(userSex);
        user.setUserAge(userAge);
        user.setUsertel(usertel);
        user.setUserdata(userdata);
        user.setUserbasixinfo(userbasixinfo);
        // ... 设置其他属性

        // 调用DAO注册用户
        UserDaoImpl userDao = new UserDaoImpl(); // UserDaoImpl是DAO的实现类
        // ... 其他代码 ...

        // 在 UserDaoImpl 调用之后
        try {
            int rowsInserted = userDao.register(user);
            if (rowsInserted > 0) {
                // 注册成功，重定向到登录页面
                response.sendRedirect("login.jsp?message=注册成功！");
            } else {
                // 注册失败，返回注册页面并显示错误消息
                request.setAttribute("error", "注册失败，请稍后再试。");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        } catch (Exception e) {
            // 注册失败，返回注册页面并显示错误消息
            request.setAttribute("error", "注册失败：" + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

}*/