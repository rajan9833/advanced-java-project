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
            // 1. Saare students mangwaye (Total count aur Courses count nikalne ke liye)
            List<StudentDTO> allStudents = studentService.fetchAllStudents();
            
            // 2. Recent 5 students mangwaye (Dashboard table ke liye)
            List<StudentDTO> recentStudents = studentService.fetchRecentStudents();

            // 3. Unique courses count karne ke liye Set ka use kiya
            Set<String> uniqueCourses = new HashSet<>();
            for (StudentDTO s : allStudents) {
                if (s.getCourse() != null) {
                    uniqueCourses.add(s.getCourse().trim().toLowerCase());
                }
            }

            // 4. Saara data JSP ke liye pack kiya
            request.setAttribute("totalStudents", allStudents.size());
            request.setAttribute("totalCourses", uniqueCourses.size());
            request.setAttribute("recentStudents", recentStudents);

            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
