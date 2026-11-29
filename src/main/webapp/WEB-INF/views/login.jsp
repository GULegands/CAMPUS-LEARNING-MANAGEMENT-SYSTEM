<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login — EduJar</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <nav class="navbar">
        <a class="brand" href="${pageContext.request.contextPath}/home">Edu<span>jar</span></a>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/home">Home</a>
            <a href="${pageContext.request.contextPath}/courses">Courses</a>
        </div>
    </nav>

    <div class="auth-box">
        <h2>Sign In to EduJar</h2>
        <p style="color: var(--text-muted); font-size: 0.88rem; margin-top: 4px;">
            Demo Student: <code>student@edujar.io</code> / <code>pass123</code>
        </p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error" style="margin-top: 12px;"><%= request.getAttribute("error") %></div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="email">Email</label>
            <input id="email" type="email" name="email" value="student@edujar.io" required>

            <label for="password">Password</label>
            <input id="password" type="password" name="password" value="pass123" required>

            <button class="btn btn-primary" style="width: 100%; margin-top: 18px;" type="submit">Login</button>
        </form>
    </div>
</div>
</body>
</html>