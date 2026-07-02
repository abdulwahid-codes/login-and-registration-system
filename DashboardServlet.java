import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
public class DashboardServlet extends HttpServlet{
        public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
            HttpSession session=req.getSession(false);
            if (session == null || session.getAttribute("username") == null) {
             res.sendRedirect("login.html");
             return;
            }
            else{
            String username = (String) session.getAttribute("username");
            res.sendRedirect("dashboard.html");
            }
        }
    
}