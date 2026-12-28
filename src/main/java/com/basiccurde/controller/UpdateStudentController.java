package com.basiccurde.controller;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.basiccurde.dto.StudentDTO;
import com.basiccurde.dto.UserDTO;
import com.basiccurde.service.StudentService;

@WebServlet("/updateStudent")

public class UpdateStudentController extends HttpServlet {
	
    private StudentService studentService = new StudentService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            StudentDTO existingStudent = studentService.fetchStudentById(id);
            request.setAttribute("student", existingStudent);
            request.getRequestDispatcher("edit-student.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
       
        int id = Integer.parseInt(request.getParameter("id"));
    	
    	try {
            String name = request.getParameter("studentName");
            String email = request.getParameter("studentEmail");
            String course = request.getParameter("studentCourse");

            StudentDTO dto = new StudentDTO(name, email, course);
            dto.setId(id);

            studentService.modifyStudent(dto);
            session.setAttribute("msg", "Student Details Updated Successfully!");
            session.setAttribute("msgType", "success");
            response.sendRedirect("listStudents");
            
    	 } catch (SQLIntegrityConstraintViolationException e) {
             session.setAttribute("msg", "Error: Email already belongs to another student!");
             session.setAttribute("msgType", "danger");
             response.sendRedirect("updateStudent?id=" + id);
         } catch (Exception e) {
             e.printStackTrace();
         }
     }
 }
