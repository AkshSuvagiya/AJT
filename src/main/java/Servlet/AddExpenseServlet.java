package Servlet;

import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.*;
import Dao.ExpenseDao;
import Dao.ExpenseDaoImpl;

@WebServlet("/AddExpenseServlet")
public class AddExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
    private ExpenseDao expDao = new ExpenseDaoImpl();
    public AddExpenseServlet() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request,response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 HttpSession hs = request.getSession();
	        int userId = (int) hs.getAttribute("userId");

	        String title = request.getParameter("title");
	        double amount = Double.parseDouble(request.getParameter("amount"));
	        String category = request.getParameter("category");
	        Date date = Date.valueOf(request.getParameter("date"));

	        Expense exp = new Expense();

	        exp.setUserId(userId);
	        exp.setTitle(title);
	        exp.setAmount(amount);
	        exp.setCategory(category);
	        exp.setExpDate(date);

	        if (expDao.addExpense(exp)) {
	            response.sendRedirect("Welcome.jsp");
	        } else {
	            response.getWriter().println("Expense not added");
	        }
		
	}

}
