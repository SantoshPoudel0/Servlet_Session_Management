import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/submit")

public class Login extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
	
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		PrintWriter out  = resp.getWriter();
		
		if(email.equals("xpoudel5@gmail.com") && password.equals("santosh123"))
		{
//		    req.setAttribute("name_key", "Santosh Poudel");
			
			HttpSession session = req.getSession();
			session.setAttribute("name_key", "Santosh Poudel");
			
		    RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
		    rd.forward(req, resp);
		}
		else
		{
		    resp.setContentType("text/html");
		    out.print("<h3 style='color:red'> Email id and password didn't matched </h3>");
		    RequestDispatcher rd = req.getRequestDispatcher("/index.html");
		    rd.include(req, resp);
		}
		
		
	}
	
	

}
