package com.basiccurde.controller;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.basiccurde.dto.StudentDTO;
import com.basiccurde.dto.UserDTO; // <-- 1. UserDTO import karna na bhulein
import com.basiccurde.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addStudent")
public class AddStudentController extends HttpServlet {
    
    private StudentService studentService = new StudentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        UserDTO user = (session != null) ? (UserDTO) session.getAttribute("loggedUser") : null;

        // ye check kre ga ki user login kr ke aay hai ki nhi 
//        if (user == null) {
//            response.sendRedirect("login.jsp");
//            return;
//        }
//       
//        if (!"ADMIN".equals(user.getRole())) {
//            session.setAttribute("msg", "Access Denied! Only ADMIN can perform this action.");
//            session.setAttribute("msgType", "danger");
//            response.sendRedirect("listStudents");
//            return;
//        }
//    

        try {
            String name = request.getParameter("studentName");
            String email = request.getParameter("studentEmail");
            String course = request.getParameter("studentCourse");

            StudentDTO dto = new StudentDTO(name, email, course);
            studentService.registerStudent(dto);

            session.setAttribute("msg", "Student Registered Successfully!");
            session.setAttribute("msgType", "success");
            response.sendRedirect("listStudents");

        } catch (SQLIntegrityConstraintViolationException e) {
            session.setAttribute("msg", "Error: This Email ID already exists!");
            session.setAttribute("msgType", "danger");
            response.sendRedirect("student-form.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("msg", "Something went wrong!");
            session.setAttribute("msgType", "danger");
            response.sendRedirect("student-form.jsp");
        }
    }
}
