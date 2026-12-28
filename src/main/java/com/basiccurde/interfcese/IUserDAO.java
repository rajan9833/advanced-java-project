package com.basiccurde.interfcese;

import com.basiccurde.dto.UserDTO;

public interface IUserDAO {
	
    
	UserDTO loginUser(String username, String password) throws Exception;

}