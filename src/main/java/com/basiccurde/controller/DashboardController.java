package com.basiccurde.controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.basiccurde.dto.StudentDTO;
import com.basiccurde.service.StudentService;

@WebServlet("/dashboard")
public class DashboardController extends HttpServlet {
    private StudentService studentService = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
           
            List<StudentDTO> allStudents = studentService.fetchAllStudents();
            
            
            List<StudentDTO> recentStudents = studentService.fetchRecentStudents();

            
            Set<String> uniqueCourses = new HashSet<>();
            for (StudentDTO s : allStudents) {
                if (s.getCourse() != null) {
                    uniqueCourses.add(s.getCourse().trim().toLowerCase());
                }
            }

           
            request.setAttribute("totalStudents", allStudents.size());
            request.setAttribute("totalCourses", uniqueCourses.size());
            request.setAttribute("recentStudents", recentStudents);

            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
