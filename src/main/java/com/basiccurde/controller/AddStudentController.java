package com.basiccurde.controller;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.basiccurde.dto.StudentDTO;
import com.basiccurde.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addStudent")
public class AddStudentController extends HttpServlet  {
	
	 private StudentService studentService = new StudentService();
	 

	 
	 @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		 	HttpSession session = request.getSession();
		 	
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
	            // Jab MySQL mein UNIQUE email duplicate ho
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

