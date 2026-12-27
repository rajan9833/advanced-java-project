package com.basiccurde.controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.basiccurde.dto.StudentDTO;
import com.basiccurde.service.StudentService;

@WebServlet("/searchStudent")
public class SearchStudentController extends HttpServlet {
    private StudentService studentService = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword");
            List<StudentDTO> filteredList = studentService.searchStudents(keyword);
            
            request.setAttribute("students", filteredList);
            request.setAttribute("searchKeyword", keyword); // Search box mein word dikhe rehne ke liye
            request.getRequestDispatcher("student-list.jsp").forward(request, response);
       
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
