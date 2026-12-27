<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Student Portal</title>
 <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css"><body class="bg-light">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width: 420px;">

    <c:if test="${not empty sessionScope.msg}">
        <div class="alert alert-${sessionScope.msgType}">${sessionScope.msg}</div>
        <c:remove var="msg" scope="session"/>
        <c:remove var="msgType" scope="session"/>
    </c:if>

    <div class="card shadow">
        <div class="card-header bg-dark text-white text-center py-3">
            <h4 class="mb-0">🔐 Portal Login</h4>
        </div>
        <div class="card-body p-4">
            <form action="login" method="post">
                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" name="username" class="form-control" placeholder="admin or staff" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" placeholder="Enter password" required>
                </div>
                <button type="submit" class="btn btn-primary w-100">Login</button>
            </form>
        </div>
        <div class="card-footer text-muted text-center small">
          
        </div>
    </div>
</div>
</body>
</html>
