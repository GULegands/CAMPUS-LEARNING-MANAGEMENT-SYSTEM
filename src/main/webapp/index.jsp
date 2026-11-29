<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.edujar.model.Course" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>EduJar — Skill & Course Platform</title>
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
                <span class="badge"><%= session.getAttribute("userName") %></span>
            <% } else { %>
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/login">Login</a>
            <% } %>
        </div>
    </nav>

    <section class="hero">
        <div>
            <h1>Best <span>courses</span> are waiting to enrich your skill</h1>
            <p>Learn practical software engineering, data science, and cloud systems with hands-on projects and real database workflows.</p>
            <form class="search-bar" action="${pageContext.request.contextPath}/courses" method="get">
                <input type="text" name="q" placeholder="Search courses or instructors...">
                <button class="btn btn-primary" type="submit">Search</button>
            </form>
        </div>
        <div class="hero-card">
            <span class="badge">Interactive Learning Studio</span>
            <h2 style="margin: 14px 0 8px;">Build Real Skills</h2>
            <p style="margin: 0 auto 18px; font-size: 0.92rem;">Track lessons, filter by domain, and enroll concurrently with JDBC transactions.</p>
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/courses">Explore All Courses</a>
        </div>
    </section>

    <div class="partners-strip">
        <span>HubSpot</span>
        <span>Loom</span>
        <span>GitLab</span>
        <span>LiveChat</span>
        <span>Monday.com</span>
    </div>

    <div class="section-header">
        <h2>Popular Courses</h2>
        <a href="${pageContext.request.contextPath}/courses" style="color:#c084fc; text-decoration:none;">View all &rarr;</a>
    </div>

    <div class="course-grid">
        <%
            List<Course> courses = (List<Course>) request.getAttribute("courses");
            if (courses != null && !courses.isEmpty()) {
                int limit = Math.min(courses.size(), 6);
                for (int i = 0; i < limit; i++) {
                    Course c = courses.get(i);
        %>
        <div class="course-card">
            <div class="course-banner <%= c.getBannerTheme() %>">
                <span class="badge"><%= c.getCategory() %></span>
                <span class="badge">&#9733; <%= c.getRating() %></span>
            </div>
            <div class="course-body">
                <div>
                    <div class="course-title"><%= c.getTitle() %></div>
                    <p style="color: var(--text-muted); font-size: 0.85rem; margin-top: 6px;">By <%= c.getInstructorName() %></p>
                </div>
                <div class="course-meta">
                    <span><%= c.getLessonsCount() %> Lessons</span>
                    <span><%= c.getSeatsAvailable() %> Seats Left</span>
                </div>
            </div>
        </div>
        <%
                }
            }
        %>
    </div>
</div>
</body>
</html>