package com.basiccurde.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	
	private static final  String url ="jdbc:mysql://localhost:3306/college_db";
	private static final String user = "root";
			
			private static final String PASSWORD = "root";
			
			static {
			        try {
			            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL ke driver ko Java se introduce karwata hai
			        } catch (ClassNotFoundException e) {
			            throw new RuntimeException("MySQL Driver nahi mila! JAR file check karein.", e);
			        }
			    }

			    
			    public static Connection getConnection() throws SQLException {
			        return DriverManager.getConnection(url, user, PASSWORD);  }
			}

