package com.basiccurde.service;

import com.basiccurde.dao.UserDAOImpl;
import com.basiccurde.dto.UserDTO;
import com.basiccurde.interfcese.IUserDAO;
import com.basiccurde.util.PasswordUtil;

public class UserService {
    
	private IUserDAO userDAO = new UserDAOImpl();

    public UserDTO authenticate(String username, String password) throws Exception {
      
    	if (username == null || password == null || username.trim().isEmpty()) {
            return null;
        }
    	String hashedPassword = PasswordUtil.hashPassword(password.trim());
        return userDAO.loginUser(username.trim(), hashedPassword);
      
        
    }
}
