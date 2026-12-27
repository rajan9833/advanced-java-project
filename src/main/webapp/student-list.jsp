<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students Directory</title>
 <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css"><body class="bg-light">
</head>
<body class="bg-light">

    <!-- 1. NAVBAR (Welcome + Role + Logout ke saath) -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
        <div class="container">
            <a class="navbar-brand fw-bold" href="dashboard">🎓 Student Portal</a>
            <div class="navbar-nav ms-auto align-items-center">
                <a class="nav-link" href="dashboard">Dashboard</a>
                <a class="nav-link active" href="listStudents">All Students</a>
                
                <span class="navbar-text text-white ms-3 me-3">
                    Welcome, <strong>${sessionScope.loggedUser.username}</strong> 
                    <span class="badge bg-warning text-dark">${sessionScope.loggedUser.role}</span>
                </span>
                <a href="logout" class="btn btn-outline-danger btn-sm">Logout</a>
            </div>
        </div>
    </nav>

<div class="container mt-4">

    <!-- Alert Message -->
    <c:if test="${not empty sessionScope.msg}">
        <div class="alert alert-${sessionScope.msgType} alert-dismissible fade show" role="alert">
            ${sessionScope.msg}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <c:remove var="msg" scope="session"/>
        <c:remove var="msgType" scope="session"/>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">Registered Students</h4>
            
            <!-- '+ Add New Student' button bhi sirf ADMIN ko dikhega -->
            <c:if test="${sessionScope.loggedUser.role == 'ADMIN'}">
                <a href="student-form.jsp" class="btn btn-success btn-sm">+ Add New Student</a>
            </c:if>
        </div>
        <div class="card-body">
            
            <!-- Search Bar -->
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
                            <!-- 2. TABLE HEADER: Sirf ADMIN ko dikhega -->
                            <c:if test="${sessionScope.loggedUser.role == 'ADMIN'}">
                                <th class="text-center">Actions</th>
                            </c:if>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="st" items="${students}">
                            <tr>
                                <td>${st.id}</td>
                                <td>${st.name}</td>
                                <td>${st.email}</td>
                                <td><span class="badge bg-info text-dark">${st.course}</span></td>
                                
                                <!-- 3. TABLE ROW: Sirf ADMIN ko Edit/Delete dikhega -->
                                <c:if test="${sessionScope.loggedUser.role == 'ADMIN'}">
                                    <td class="text-center">
                                        <a href="updateStudent?id=${st.id}" class="btn btn-warning btn-sm">Edit</a>
                                        <a href="deleteStudent?id=${st.id}" class="btn btn-danger btn-sm" onclick="return confirm('Delete this student?');">Delete</a>
                                    </td>
                                </c:if>
                            </tr>
                        </c:forEach>
                        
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
