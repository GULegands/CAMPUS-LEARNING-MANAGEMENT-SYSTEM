package com.edujar.servlet;

import com.edujar.dao.CourseDao;
import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Course;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {
    private final CourseDao courseDao = new CourseDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String category = req.getParameter("category");
        String query = req.getParameter("q");

        try {
            List<Course> courses = courseDao.findFiltered(category, query);
            req.setAttribute("courses", courses);
            req.setAttribute("selectedCategory", category != null ? category : "All");
            req.setAttribute("searchQuery", query != null ? query : "");
            req.getRequestDispatcher("/WEB-INF/views/courses.jsp").forward(req, resp);
        } catch (CoursePlatformException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/courses.jsp").forward(req, resp);
        }
    }
}