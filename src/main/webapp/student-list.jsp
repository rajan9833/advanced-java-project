<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Students List</title></head>
<body>
    <h2>All Registered Students</h2>
    <a href="student-form.jsp">+ Add New Student</a>
    <br><br>

    <table border="1" cellpadding="8" cellspacing="0">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="st" items="${students}">
            <tr>
                <td>${st.id}</td>
                <td>${st.name}</td>
                <td>${st.email}</td>
                <td>${st.course}</td>
                <td>
                    <a href="updateStudent?id=${st.id}">Edit</a> | 
                    <a href="deleteStudent?id=${st.id}" onclick="return confirm('Delete this student?');">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
