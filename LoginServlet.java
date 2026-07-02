import java.util.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class LoginServlet extends HttpServlet{
    public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
                String username=req.getParameter("username");
                String password=req.getParameter("password");

                PrintWriter out=res.getWriter();

                try{
                    Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/login_system","root","password");

                    PreparedStatement check=con.prepareStatement("select 1 from users where username=? and password=?");
                    check.setString(1,username);
                    check.setString(2,password);
                    ResultSet rs=check.executeQuery();

                    if(rs.next()){

                    HttpSession session=req.getSession();
                    session.setAttribute("username",username);   
                    
                    
                     res.sendRedirect("dashboard.html");   
                    }
                    else{
                        res.sendRedirect("error.html");
                    }
                }
                catch(Exception e){
                    res.sendRedirect("error.html");
                }
    }
}