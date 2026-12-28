package com.basiccurde.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/logout")
public class LogoutController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // false ka matlab: agar purana session hai toh lo, naya mat banao
      
    	HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); 
        }
        
      
        // Naya session banakar logout message dikhayein
        
        HttpSession newSession = request.getSession(true);
        newSession.setAttribute("msg", "You have been logged out successfully.");
        
        newSession.setAttribute("msgType", "success");
        
        response.sendRedirect("login.jsp");
    
    }
}
