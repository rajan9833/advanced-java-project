package com.basiccurde.controller;

import java.io.IOException;
import java.util.List;

import com.basiccurde.dto.StudentDTO;
import com.basiccurde.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listStudents")
public class ListStudentController extends HttpServlet {
    private StudentService studentService = new StudentService();
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      
    	try {
        	List<StudentDTO> studentList = studentService.fetchAllStudents();
       
        	request.setAttribute("students", studentList);
         
        	request.getRequestDispatcher("student-list.jsp").forward(request, response);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
