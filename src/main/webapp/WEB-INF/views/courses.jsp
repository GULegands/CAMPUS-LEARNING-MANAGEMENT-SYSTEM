<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.edujar.model.Course" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Courses — EduJar</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <nav class="navbar">
        <a class="brand" href="${pageContext.request.contextPath}/home">Edu<span>jar</span></a>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/home">Home</a>
            <a href="${pageContext.request.contextPath}/courses">Courses</a>
            <% if (session.getAttribute("userName") != null) { %>
                <span class="badge"><%= session.getAttribute("userSummary") %></span>
            <% } else { %>
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/login">Login</a>
            <% } %>
        </div>
    </nav>

    <h1 style="margin-bottom: 16px;">Course Catalog</h1>

    <%
        String flashMsg = (String) session.getAttribute("flashMessage");
        String flashErr = (String) session.getAttribute("flashError");
        if (flashMsg != null) { session.removeAttribute("flashMessage");
    %>
        <div class="alert alert-success"><%= flashMsg %></div>
    <% } if (flashErr != null) { session.removeAttribute("flashError"); %>
        <div class="alert alert-error"><%= flashErr %></div>
    <% } %>

    <%
        String selectedCategory = (String) request.getAttribute("selectedCategory");
        if (selectedCategory == null) selectedCategory = "All";
        String[] categories = {"All", "Finance", "Development", "Data Science", "Design", "Cloud"};
    %>

    <div class="pills">
        <% for (String cat : categories) { %>
            <a class="pill <%= cat.equalsIgnoreCase(selectedCategory) ? "active" : "" %>"
               href="${pageContext.request.contextPath}/courses?category=<%= cat %>"><%= cat %></a>
        <% } %>
    </div>

    <div class="course-grid">
        <%
            List<Course> courses = (List<Course>) request.getAttribute("courses");
            if (courses != null && !courses.isEmpty()) {
                for (Course c : courses) {
        %>
        <div class="course-card">
            <div class="course-banner <%= c.getBannerTheme() %>">
                <span class="badge"><%= c.getCategory() %></span>
                <span class="badge">&#9733; <%= c.getRating() %></span>
            </div>
            <div class="course-body">
                <div>
                    <div class="course-title"><%= c.getTitle() %></div>
                    <p style="color: var(--text-muted); font-size: 0.85rem; margin-top: 6px;">Instructor: <%= c.getInstructorName() %></p>
                </div>
                <div>
                    <div class="course-meta" style="margin-bottom: 12px;">
                        <span><%= c.getLessonsCount() %> Lessons</span>
                        <span><%= c.getSeatsAvailable() %> Seats</span>
                    </div>
                    <form action="${pageContext.request.contextPath}/enroll" method="post">
                        <input type="hidden" name="courseId" value="<%= c.getId() %>">
                        <button class="btn btn-primary" style="width:100%;" type="submit">Enroll Now</button>
                    </form>
                </div>
            </div>
        </div>
        <%
                }
            } else {
        %>
            <p style="color: var(--text-muted);">No courses match your filter.</p>
        <% } %>
    </div>
</div>
</body>
</html>