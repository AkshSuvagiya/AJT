package Servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import Util.DBUtil;

@WebServlet("/ViewExpenseServlet")
public class ViewExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ViewExpenseServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request,response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 ArrayList<Expense> list = new ArrayList<>();

		    try {

		        HttpSession session = request.getSession(false);

		        if(session == null || session.getAttribute("userId") == null){
		            response.sendRedirect("Login.jsp");
		            return;
		        }

		        int userId = (int) session.getAttribute("userId");

		        Connection con = DBUtil.getConnection();

		        String query = "SELECT * FROM expense WHERE user_id = ?";

		        PreparedStatement ps = con.prepareStatement(query);

		        ps.setInt(1, userId);

		        ResultSet rs = ps.executeQuery();

		        while(rs.next()){

		            Expense e = new Expense();

		            e.setExId(rs.getInt("ex_id"));
		            e.setUserId(rs.getInt("user_id"));
		            e.setTitle(rs.getString("title"));
		            e.setAmount(rs.getDouble("amount"));
		            e.setCategory(rs.getString("category"));
		            e.setExpDate(rs.getDate("exp_date"));

		            list.add(e);
		        }

		        request.setAttribute("expenses", list);

		        RequestDispatcher rd = request.getRequestDispatcher("viewExpenses.jsp");
		        rd.forward(request, response);

		    }
		    catch(Exception e){
		        e.printStackTrace();
		    }
		
	}

}
