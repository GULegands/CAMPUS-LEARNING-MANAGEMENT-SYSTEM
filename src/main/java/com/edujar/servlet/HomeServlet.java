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

@WebServlet({"", "/home"})
public class HomeServlet extends HttpServlet {
    private final CourseDao courseDao = new CourseDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Course> popularCourses = courseDao.findAll();
            req.setAttribute("courses", popularCourses);
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        } catch (CoursePlatformException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        }
    }
}