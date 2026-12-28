package com.basiccurde.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.basiccurde.dto.UserDTO;
import com.basiccurde.service.StudentService;

@WebServlet("/deleteStudent")
public class DeleteStudentController extends HttpServlet {
    private StudentService studentService = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
         
    	HttpSession session = request.getSession(false);
    	
    	UserDTO user = (session != null) ? (UserDTO) session.getAttribute("loggedUser") : null;

    	
//    	if (user == null) {
//    	    response.sendRedirect("login.jsp");
//    	    return;
//    	}
//    	if (!"ADMIN".equals(user.getRole())) {
//    	    session.setAttribute("msg", "Access Denied! Only ADMIN can perform this action.");
//    	    session.setAttribute("msgType", "danger");
//    	    response.sendRedirect("listStudents");
//    	    return;
//    	}

    	
    	try {
    		
            int id = Integer.parseInt(request.getParameter("id"));
            studentService.removeStudent(id);
            
            session.setAttribute("msg", "Student Deleted Successfully!");
            session.setAttribute("msgType", "warning");
            response.sendRedirect("listStudents");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
