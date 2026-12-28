package com.basiccurde.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class PasswordUtil {
	public static String hashPassword(String plainPassword) {
	
		
		 try {
			 
			// Algorithm select kiya ha aur hm java ko bol rhe hai ki hm ko SHA - 256 hashing mechanisam chey ye sepical algrothim ha java me 
	            MessageDigest md = MessageDigest.getInstance("SHA-256");
	            // passworde ko brek krna aur byte me store krna ku ki Seedha a,b,c hassing nhi hota ha phele number me balna ha 
	            byte[] hashBytes = md.digest(plainPassword.getBytes(StandardCharsets.UTF_8));
	            //byte ko readable me convert krna 
	            StringBuilder hexString = new StringBuilder();

	            for (byte b : hashBytes) {
	                String hex = Integer.toHexString(0xff & b);
	                if (hex.length() == 1) hexString.append('0');
	                hexString.append(hex);
	            }
	            return hexString.toString();
		 }catch (Exception e) {
	            throw new RuntimeException("Error hashing password", e);
	        }
	}
	}

