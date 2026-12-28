package com.basiccurde.controller;

import java.io.IOException;

import com.basiccurde.dto.UserDTO;
import com.basiccurde.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private UserService userService = new UserService();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	HttpSession session = request.getSession();
    	
    	try {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            
           
            
            // user DTO se user name aur passworde nikal rha hai aur authentication methode define ha service m  
            UserDTO user = userService.authenticate(username, password);
            
            if (user != null) {
               
                session.setAttribute("loggedUser", user);
              
                session.setMaxInactiveInterval(30 * 60);//1800 Seconde

                response.sendRedirect("dashboard");
                
            } else {
                session.setAttribute("msg", "Invalid Username or Password!");
                session.setAttribute("msgType", "danger");
                response.sendRedirect("login.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }}