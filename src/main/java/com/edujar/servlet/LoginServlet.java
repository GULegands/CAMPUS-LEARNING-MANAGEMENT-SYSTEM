package com.edujar.servlet;

import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Instructor;
import com.edujar.model.Student;
import com.edujar.model.User;
import com.edujar.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = authenticate(email, password);
            HttpSession session = req.getSession(true);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getFullName());
            session.setAttribute("userSummary", user.getDashboardSummary());
            resp.sendRedirect(req.getContextPath() + "/courses");
        } catch (CoursePlatformException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }

    private User authenticate(String email, String password) throws CoursePlatformException {
        String sql = "SELECT id, full_name, email, role FROM users WHERE email = ? AND password_hash = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    throw new CoursePlatformException("Invalid email or password.");
                }
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                String mail = rs.getString("email");
                String role = rs.getString("role");

                if ("INSTRUCTOR".equalsIgnoreCase(role)) {
                    return new Instructor(id, name, mail, "Full-Stack & Cloud");
                }
                return new Student(id, name, mail, 3);
            }
        } catch (SQLException e) {
            throw new CoursePlatformException("Login database error", e);
        }
    }
}