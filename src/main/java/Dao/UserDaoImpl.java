package Dao;

import java.sql.*;

import com.mysql.cj.protocol.Resultset;

import Servlet.User;
import Util.DBUtil;

public class UserDaoImpl implements UserDao {

	@Override
	public User validUser(String usern, String passw) {
		String query="select * from users where name = ? and Password = ?";
		
		try (Connection cn=DBUtil.getConnection();
			PreparedStatement ps=cn.prepareStatement(query); 
			){
			ps.setString(1, usern);
			ps.setString(2,passw);
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {
	            User user = new User();
	            user.setId(rs.getInt("id"));   
	            user.setUsername(rs.getString("name"));
	            user.setEmail(rs.getString("email"));
	            return user;
	        }
			
		}
		catch(SQLException st) {
		st.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean addUser(User user) {
		String query="insert into users (name,Password,email) values (?,?,?) ";
		try(Connection con=DBUtil.getConnection();
			PreparedStatement ps=con.prepareStatement(query);
				){
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getEmail());
			int r=ps.executeUpdate();
			return r>0;
			
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

}
