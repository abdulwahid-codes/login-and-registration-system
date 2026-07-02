import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        PrintWriter out=res.getWriter();

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login_system", "root", "password");

            PreparedStatement check = con.prepareStatement("select * from users where username=? or email =?");
            check.setString(1, username);
            check.setString(2, email);

            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                res.sendRedirect("error.html");
            } else {
                PreparedStatement save = con.prepareStatement("insert into users(username,email,password)values(?,?,?)");
                save.setString(1, username);
                save.setString(2, email);
                save.setString(3,password);
                int rows = save.executeUpdate();
                if (rows > 0) {
                    res.sendRedirect("success.html");
                }
                else{
                    res.sendRedirect("error.html");
                }
            }
        } catch (Exception e) {
            out.println(e);
        }
    }
}
