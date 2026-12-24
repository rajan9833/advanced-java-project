<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students Directory</title>
 <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css"><body class="bg-light">
<div class="container mt-5">

    <!-- Success/Error Alert Message -->
    <c:if test="${not empty sessionScope.msg}">
        <div class="alert alert-${sessionScope.msgType} alert-dismissible fade show" role="alert">
            ${sessionScope.msg}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <!-- Ek baar dikhane ke baad session se message hata dein -->
        <c:remove var="msg" scope="session"/>
        <c:remove var="msgType" scope="session"/>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">Registered Students</h4>
            <a href="student-form.jsp" class="btn btn-success btn-sm">+ Add New Student</a>
        </div>
        <div class="card-body">
            
            <!-- Search Bar Form (GET request to SearchStudentController) -->
            
            <form action="searchStudent" method="get" class="row g-2 mb-4">
                <div class="col-md-8">
                    <input type="text" name="keyword" value="${searchKeyword}" class="form-control" placeholder="Search by name, email, or course...">
                </div>
                <div class="col-md-4 d-flex gap-2">
                    <button type="submit" class="btn btn-primary w-100">Search</button>
                    <a href="listStudents" class="btn btn-secondary">Reset</a>
                </div>
            </form>

            <!-- Students Table -->
            <div class="table-responsive">
                <table class="table table-bordered table-hover align-middle">
                    <thead class="table-secondary">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Course</th>
                            <th class="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="st" items="${students}">
                            <tr>
                                <td>${st.id}</td>
                                <td>${st.name}</td>
                                <td>${st.email}</td>
                                <td><span class="badge bg-info text-dark">${st.course}</span></td>
                                <td class="text-center">
                                    <a href="updateStudent?id=${st.id}" class="btn btn-warning btn-sm">Edit</a>
                                    <a href="deleteStudent?id=${st.id}" class="btn btn-danger btn-sm" onclick="return confirm('Delete this student?');">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <!-- Agar search mein koi record na mile -->
                        <c:if test="${empty students}">
                            <tr>
                                <td colspan="5" class="text-center text-muted py-3">No student records found.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
