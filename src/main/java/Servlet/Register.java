package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Dao.UserDao;
import Dao.UserDaoImpl;


@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       UserDao userdao =new UserDaoImpl();

    public Register() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request,response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String un=request.getParameter("Username");
		String pw=request.getParameter("Password");
		String email=request.getParameter("Email");
		User user= new User();
		user.setPassword(pw);
		user.setEmail(email);
		user.setUsername(un);
		if(userdao.addUser(user)){
			response.sendRedirect("Login.jsp?result=success");
		}
		else {
			response.sendRedirect("Register.jsp?error=1");
		}
		
	}

}
