<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - basicCurde</title>
 <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css"><body class="bg-light">
</head>
<body class="bg-light">

    <!-- Top Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="dashboard">🎓 Student Portal</a>
        <div class="navbar-nav ms-auto align-items-center">
            <a class="nav-link" href="dashboard">Dashboard</a>
            <a class="nav-link" href="listStudents">All Students</a>

            <!-- YAHAN PASTE KAREIN (Welcome + Role + Logout) -->
            <span class="navbar-text text-white ms-3 me-3">
                Welcome, <strong>${sessionScope.loggedUser.username}</strong> 
                <span class="badge bg-warning text-dark">${sessionScope.loggedUser.role}</span>
            </span>
            <a href="logout" class="btn btn-outline-danger btn-sm">Logout</a>
        </div>
    </div>
</nav>


    <div class="container mt-4">
        <h3 class="mb-4 text-dark">Dashboard Overview</h3>

        <!-- 3 Summary Cards -->
        <div class="row g-3 mb-4">
            <!-- Card 1: Total Students -->
            <div class="col-md-4">
                <div class="card text-white bg-primary shadow-sm h-100">
                    <div class="card-body">
                        <h6 class="card-title text-uppercase">Total Students</h6>
                        <h2 class="display-5 fw-bold">${totalStudents}</h2>
                        <a href="listStudents" class="text-white text-decoration-none small">View full directory &rarr;</a>
                    </div>
                </div>
            </div>

            <!-- Card 2: Total Courses -->
            <div class="col-md-4">
                <div class="card text-white bg-info shadow-sm h-100">
                    <div class="card-body">
                        <h6 class="card-title text-uppercase">Active Courses</h6>
                        <h2 class="display-5 fw-bold">${totalCourses}</h2>
                        <span class="small">Unique courses enrolled</span>
                    </div>
                </div>
            </div>

            <!-- Card 3: Quick Actions -->
            <div class="col-md-4">
                <div class="card bg-white border-0 shadow-sm h-100">
                    <div class="card-body d-flex flex-column justify-content-between">
                        <div>
                            <h6 class="card-title text-muted text-uppercase">Quick Actions</h6>
                            <p class="small text-secondary mb-2">Manage student records or search directory.</p>
                        </div>
                        <div class="d-flex gap-2">
                            <a href="student-form.jsp" class="btn btn-primary btn-sm w-100">+ Register</a>
                            <a href="listStudents" class="btn btn-outline-dark btn-sm w-100">Search</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Recent Registrations Table -->
        <div class="card shadow-sm">
            <div class="card-header bg-white d-flex justify-content-between align-items-center">
                <h5 class="mb-0">Recently Added Students (Top 5)</h5>
                <a href="listStudents" class="btn btn-sm btn-outline-primary">View All</a>
            </div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Course</th>
                                <th class="text-center">Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="st" items="${recentStudents}">
                                <tr>
                                    <td>#${st.id}</td>
                                    <td class="fw-semibold">${st.name}</td>
                                    <td>${st.email}</td>
                                    <td><span class="badge bg-secondary">${st.course}</span></td>
                                    <td class="text-center">
                                        <a href="updateStudent?id=${st.id}" class="btn btn-outline-warning btn-sm">Edit</a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty recentStudents}">
                                <tr>
                                    <td colspan="5" class="text-center text-muted py-4">No students registered yet.</td>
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
