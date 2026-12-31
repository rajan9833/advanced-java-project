package com.basiccurde.service;

import java.util.List;

import com.basiccurde.dao.StudentDAOImpl;
import com.basiccurde.dto.StudentDTO;
import com.basiccurde.interfcese.IStudentDAO;
import com.basiccurde.util.EmailUtil;

public class StudentService {
	 private IStudentDAO studentDAO = new StudentDAOImpl();
	   
	 
	 public boolean registerStudent(StudentDTO student )throws Exception {
		 if (student == null) {
		        throw new IllegalArgumentException("Student data cannot be null");
		    }
		 if (student.getName() != null) {
		        student.setName(student.getName().trim());
		    }

		    if (student.getEmail() != null) {
		        student.setEmail(student.getEmail().trim().toLowerCase());
		    }

		    if (student.getCourse() != null) {
		        student.setCourse(student.getCourse().trim());
		    }
		  
		    boolean isSaved = studentDAO.saveStudent(student);

		    // 2. Agar save ho gaya, toh student ko automatic mail bhejein
		    if (isSaved) {
		        new Thread(() -> {
		            EmailUtil.sendmail(student.getEmail(), student.getName(), student.getCourse());
		        }).start();
		    }

		    return isSaved;
		}
	 
	 
	 
	  public List<StudentDTO> fetchAllStudents() throws Exception {
	        return studentDAO.getAllStudents();
	    }
	  
	  
	    public StudentDTO fetchStudentById(int id) throws Exception {
	        return studentDAO.getStudentById(id);
	    }

	    public boolean modifyStudent(StudentDTO student) throws Exception {
	        if (student.getName() != null) {
	            student.setName(student.getName().trim());
	        }
	        return studentDAO.updateStudent(student);
	    }

	    public boolean removeStudent(int id) throws Exception {
	        return studentDAO.deleteStudent(id);
	    }
	
	    
	    public List<StudentDTO> searchStudents(String keyword) throws Exception {
	        if (keyword == null || keyword.trim().isEmpty()) {
	            return studentDAO.getAllStudents(); // Khali search par saare records dikhayega
	        }
	        return studentDAO.searchStudents(keyword.trim());
	    }

	    public List<StudentDTO> fetchRecentStudents() throws Exception {
	        return studentDAO.getRecentStudents();
	    }

}
	  
	
	 
