<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Edit Student</title></head>
<body>
    <h2>Edit Student Details</h2>
    <form action="updateStudent" method="post">
        Student ID: <br><input type="text" name="id" value="${student.id}" readonly><br><br>
        Name: <br><input type="text" name="studentName" value="${student.name}" required><br><br>
        Email: <br><input type="email" name="studentEmail" value="${student.email}" required><br><br>
        Course: <br><input type="text" name="studentCourse" value="${student.course}" required><br><br>
        <button type="submit">Update Student</button>
    </form>
    <br>
    <a href="listStudents">Cancel & Back to List</a>
</body>
</html>
