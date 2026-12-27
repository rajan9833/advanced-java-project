package com.basiccurde.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

import com.basiccurde.dto.UserDTO;
import com.basiccurde.interfcese.IUserDAO;
import com.basiccurde.util.DBUtil;

public class UserDAOImpl implements IUserDAO{
	private static final String CALL_LOGIN = "{call sp_loginUser(?, ?)}";
	@Override
	public UserDTO loginUser(String username, String password) throws Exception {
		// TODO Auto-generated method stub
		
		UserDTO user = null;
        try (Connection con = DBUtil.getConnection();
             CallableStatement cs = con.prepareCall(CALL_LOGIN)) {
            
            cs.setString(1, username);
            cs.setString(2, password);
            
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    user = new UserDTO();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setRole(rs.getString("role"));
                }
            }
        }
        return user;
    }
}