package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import Dao.UserDao;
import Dao.UserDaoImpl;


@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       private static UserDao userDao= new UserDaoImpl();

    public Login() {
        super();
       
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request,response);
}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String usern=request.getParameter("Username");
		String passw=request.getParameter("Password");
		System.out.println("Username received: " + usern);
		System.out.println("Password received: " + passw);
		User user= userDao.validUser(usern,passw);
		
		if(user != null) {
			HttpSession hs1=request.getSession();
			hs1.setAttribute("username", usern);
			hs1.setAttribute("userId", user.getId());
			response.sendRedirect("Welcome.jsp");
		}
	
		else {
			response.sendRedirect("Login.jsp?error=1");
		}
	}

}
