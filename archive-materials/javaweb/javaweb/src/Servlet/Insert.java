package Servlet;

import JavaBean.DbUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/insert")
public class Insert extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");//设置字符编码，避免出现乱码
        String id = request.getParameter("userPwd");
        String name = request.getParameter("username");
        String sex = request.getParameter("sex");
        String age = request.getParameter("age");
        String email = request.getParameter("email");
        String sql1 = "Insert into stu_ info(id,name,sex,age,email)";
        String sql2 = "values(" + id + ",'" + name + "','" + sex + "," + age + "," + email + ")";
        String sql = sql1 + sql2;
        DbUtil run = new DbUtil();
        int n = run.updateSQL(sql);
        if (n >= 0) {
            request.getRequestDispatcher("success.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}



