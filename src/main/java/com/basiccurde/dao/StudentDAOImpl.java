package com.basiccurde.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.basiccurde.dto.StudentDTO;
import com.basiccurde.interfcese.IStudentDAO;
import com.basiccurde.util.DBUtil;


public class StudentDAOImpl implements IStudentDAO {
	
	
		private static final String CALL_INSERT_SP = "{call sp_insertStudent(?, ?, ?)}";
	    private static final String CALL_GET_ALL_SP = "{call sp_getAllStudents()}";
		private static final String CALL_GET_BY_ID = "{call sp_getStudentById(?)}";
		private static final String CALL_UPDATE = "{call sp_updateStudent(?, ?, ?, ?)}";
		private static final String CALL_DELETE = "{call sp_deleteStudent(?)}";
		private static final String CALL_SEARCH = "{call sp_searchStudents(?)}";
		private static final String CALL_RECENT = "{call sp_getRecentStudents()}";
    
    @Override
	public boolean saveStudent(StudentDTO student) throws Exception {
		// TODO Auto-generated method stub
		
		
		try(Connection con = DBUtil.getConnection();
				
				CallableStatement cs  = con.prepareCall(CALL_INSERT_SP) ){
				
			
				 cs.setString(1,student.getName());
				 cs.setString(2, student.getEmail());
				 cs.setString(3, student.getCourse());
				 return cs.executeUpdate()>0;
		}
		
		
	}
	
	
	public List<StudentDTO> getAllStudents() throws Exception {
		
		// TODO Auto-generated method stub
		
		
		 List<StudentDTO> list = new ArrayList<>();
		 
		try(Connection con = DBUtil.getConnection();
				CallableStatement cs = con.prepareCall(CALL_GET_ALL_SP);
				
				ResultSet rs = cs.executeQuery()){
			
			while(rs.next()) {
				
				 StudentDTO dto = new StudentDTO();
				 
					 dto.setId(rs.getInt("id"));
					 dto.setName(rs.getString("name"));
					 dto.setEmail(rs.getString("email"));
					 dto.setCourse(rs.getString("course"));
					 list.add(dto);
			
			}
		}
		
		return list;
	}


	@Override
	public StudentDTO getStudentById(int id) throws Exception {
		// TODO Auto-generated method stub
		
		 StudentDTO dto = null;
		try(Connection con = DBUtil.getConnection();
			CallableStatement cs= con.prepareCall(CALL_GET_BY_ID)){
			
		cs.setInt(1, id);
		
		try(  ResultSet rs=cs.executeQuery()){
			if(rs.next()) {
				dto = new StudentDTO();
				dto.setId(rs.getInt("id"));
				dto.setName(rs.getString("name"));
				dto.setEmail(rs.getString("email"));
				 dto.setCourse(rs.getString("course"));
			}
		}
		
		}
		return dto;
	}


	@Override
	public boolean updateStudent(StudentDTO student) throws Exception {
		// TODO Auto-generated method stub
		
		try(Connection con = DBUtil.getConnection();
				
			CallableStatement cs = con.prepareCall(CALL_UPDATE)){
			cs.setInt(1, student.getId());
			cs.setString(2,student.getName() );
			cs.setString(3,student.getEmail() );
			cs.setString(4,student.getCourse() );
			return cs.executeUpdate()>0;
	
		}
	}


	@Override
	public boolean deleteStudent(int id) throws Exception {
		// TODO Auto-generated method stub
		
		try(Connection con =DBUtil.getConnection();
				CallableStatement cs = con.prepareCall(CALL_DELETE )){
			   cs.setInt(1, id);
	            return cs.executeUpdate() > 0;
		}
	
	}


	@Override
	public List<StudentDTO> searchStudents(String keyword) throws Exception {
		// TODO Auto-generated method stub
		 List<StudentDTO> list = new ArrayList<>();
		 
		 try (Connection con = DBUtil.getConnection();
		         CallableStatement cs = con.prepareCall(CALL_SEARCH)) {
		        
		        cs.setString(1, keyword);
		        
		        try (ResultSet rs = cs.executeQuery()) {
		            while (rs.next()) {
		                StudentDTO dto = new StudentDTO();
		                dto.setId(rs.getInt("id"));
		                dto.setName(rs.getString("name"));
		                dto.setEmail(rs.getString("email"));
		                dto.setCourse(rs.getString("course"));
		                list.add(dto);
		            }
		        }
		    }
		    return list;
		}
	@Override
	public List<StudentDTO> getRecentStudents() throws Exception {
	    List<StudentDTO> list = new ArrayList<>();
	    try (Connection con = DBUtil.getConnection();
	         CallableStatement cs = con.prepareCall(CALL_RECENT);
	         ResultSet rs = cs.executeQuery()) {
	        while (rs.next()) {
	            StudentDTO dto = new StudentDTO();
	            dto.setId(rs.getInt("id"));
	            dto.setName(rs.getString("name"));
	            dto.setEmail(rs.getString("email"));
	            dto.setCourse(rs.getString("course"));
	            list.add(dto);
	        }
	    }
	    return list;
	}
}
