package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Servlet.Expense;
import Util.DBUtil;

public class ExpenseDaoImpl implements ExpenseDao {

	@Override
	public boolean addExpense(Expense exp) {
		 String query = "insert into expense(user_id,title,amount,category,exp_date) values (?,?,?,?,?)";

	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setInt(1, exp.getUserId());
	            ps.setString(2, exp.getTitle());
	            ps.setDouble(3, exp.getAmount());
	            ps.setString(4, exp.getCategory());
	            ps.setDate(5, exp.getExpDate());

	            int r = ps.executeUpdate();

	            return r > 0;

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
		return false;
	}

}
