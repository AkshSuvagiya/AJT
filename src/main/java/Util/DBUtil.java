package Util;

import java.sql.Connection;
import java.sql.*;

public class DBUtil {
	private static final String URL="jdbc:mysql://localhost:3306/project";
	private static final String Username="root";
	private static final String Password="root";
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,Username,Password);
	}
}
