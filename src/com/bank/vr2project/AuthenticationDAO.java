package com.bank.vr2project;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationDAO {
	private Map<String, UserDTO> users = new HashMap<>();

	public AuthenticationDAO() {
		users.put("asma", new UserDTO("asma", "asma", "admin"));
		users.put("husna", new UserDTO("husna", "husna", "user"));
		users.put("fouziya", new UserDTO("fouziya", "fouziya", "user"));
	}

	public UserDTO login(String username, String password) {
		UserDTO user = users.get(username);
		//if user name is not present
		if(user==null)
			return null;
		
		//if user is matching
		if (username.equals(user.getUsername()) && password.equals(user.getPassword()))
			return user;
		return null;
	}

	public static void main(String args[]) {
		AuthenticationDAO dao = new AuthenticationDAO();
		UserDTO user=dao.login("asma","asma");
		if(user!=null) {
			System.out.println("sucess");
			System.out.println("Username "+user.getUsername()+" Logged in as "+user.getRole());
			
		}
		else
			System.out.println("Invalid credential");
	}

}
