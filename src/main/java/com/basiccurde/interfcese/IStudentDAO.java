package com.basiccurde.interfcese;

import java.util.List;

import com.basiccurde.dto.StudentDTO;

public interface IStudentDAO {

	
	boolean saveStudent(StudentDTO student) throws Exception;
	
	
	List<StudentDTO>getAllStudents()throws Exception; 
	
	 
	StudentDTO getStudentById(int id) throws Exception;
	
	
	boolean updateStudent(StudentDTO student) throws Exception;
	
	
	boolean deleteStudent(int id ) throws Exception;
	
	
	List<StudentDTO> searchStudents(String keyword) throws Exception;
	List<StudentDTO> getRecentStudents() throws Exception;
}
