package com.basiccurde;

import java.io.IOException;

import com.basiccurde.dto.UserDTO;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {
	
	   @Override
	    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
	            throws IOException, ServletException {
		   
		   HttpServletRequest request = (HttpServletRequest) req;
	        HttpServletResponse response = (HttpServletResponse) res;
	        
	        String uri = request.getRequestURI();  // ye dekha ga user kon sa url mang rha hai 
	       
	        if(uri.endsWith("login.jsp") || uri.endsWith("/login") || uri.contains("/css/")){
	        		
	        		chain.doFilter(request, response);
            return;
            }
	      
	        HttpSession session = request.getSession(false);
	        
	        UserDTO user = (session!= null)?(UserDTO) session.getAttribute("loggedUser"):null;
	        
	        if (user == null) {
	            // Bina login ke koi bhi page kholne par seedha login.jsp par bhej dega
	            response.sendRedirect("login.jsp");
	            return;
	        }
	        
	     // 3. Role-Based Authorization Check (Admin-only URLs)
	        boolean isAdminPage = uri.endsWith("/addStudent") || uri.endsWith("/updateStudent") 
	                           || uri.endsWith("/deleteStudent") || uri.endsWith("student-form.jsp") 
	                           || uri.endsWith("edit-student.jsp");
	       
	        if (isAdminPage && !"ADMIN".equals(user.getRole())) {
	            session.setAttribute("msg", "Access Denied! Only ADMIN can access this page.");
	            session.setAttribute("msgType", "danger");
	            response.sendRedirect("dashboard");
	            return;
	        }
	        
	        chain.doFilter(request, response);
	   }

}
