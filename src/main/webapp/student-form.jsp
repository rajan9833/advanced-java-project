<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Add Student</title></head>
<body>
    <h2>Student Registration Form</h2>
    <form action="addStudent" method="post">
        Name: <br><input type="text" name="studentName" required><br><br>
        Email: <br><input type="email" name="studentEmail" required><br><br>
        Course: <br><input type="text" name="studentCourse" required><br><br>
        <button type="submit">Save Student</button>
    </form>
    <br>
    <a href="listStudents">View All Students</a>
</body>
</html>
