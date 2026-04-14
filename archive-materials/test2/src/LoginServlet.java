import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("login-email");
        String password = request.getParameter("login-password");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = jdbc.getCon(); // Get database connection from your jdbc class

            // Prepare SQL statement
            String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            // Execute the query
            rs = ps.executeQuery();

            if (rs.next()) {
                // Login successful
                jakarta.servlet.http.HttpSession session = request.getSession();
                session.setAttribute("email", email); // Store user's email in session
                response.sendRedirect("welcome.jsp"); // Redirect to welcome page
            } else {
                // Login failed
                response.sendRedirect("login.jsp?error=invalid"); // Redirect back to login page with error message
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("login.jsp?error=failed"); // Redirect back to login page with error message
        } finally {
            jdbc.close(rs, ps, con); // Close ResultSet, PreparedStatement, and Connection
        }
    }
}
