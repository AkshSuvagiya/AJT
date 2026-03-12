package Dao;

import Servlet.User;

public interface UserDao {
	User validUser(String usern, String passw);

	boolean addUser(User user);
}
