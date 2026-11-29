package com.edujar.dao;

import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Course;
import com.edujar.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseDao implements GenericDao<Course, Integer> {

    @Override
    public Optional<Course> findById(Integer id) throws CoursePlatformException {
        String sql = "SELECT * FROM courses WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new CoursePlatformException("Error fetching course by id " + id, e);
        }
    }

    @Override
    public List<Course> findAll() throws CoursePlatformException {
        return findFiltered(null, null);
    }

    public List<Course> findFiltered(String category, String query) throws CoursePlatformException {
        StringBuilder sql = new StringBuilder("SELECT * FROM courses WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (category != null && !category.isBlank() && !"All".equalsIgnoreCase(category)) {
            sql.append(" AND category = ?");
            params.add(category.trim());
        }
        if (query != null && !query.isBlank()) {
            sql.append(" AND (LOWER(title) LIKE ? OR LOWER(instructor_name) LIKE ?)");
            String pattern = "%" + query.trim().toLowerCase() + "%";
            params.add(pattern);
            params.add(pattern);
        }
        sql.append(" ORDER BY rating DESC, id ASC");

        List<Course> results = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
            return results;
        } catch (SQLException e) {
            throw new CoursePlatformException("Error querying courses", e);
        }
    }

    @Override
    public Course save(Course course) throws CoursePlatformException {
        String sql = "INSERT INTO courses (title, category, instructor_name, lessons_count, rating, seats_available, banner_theme) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, course.getTitle());
            stmt.setString(2, course.getCategory());
            stmt.setString(3, course.getInstructorName());
            stmt.setInt(4, course.getLessonsCount());
            stmt.setDouble(5, course.getRating());
            stmt.setInt(6, course.getSeatsAvailable());
            stmt.setString(7, course.getBannerTheme());
            stmt.executeUpdate();
            return course;
        } catch (SQLException e) {
            throw new CoursePlatformException("Error saving course", e);
        }
    }

    public boolean decrementSeat(Connection conn, int courseId) throws SQLException {
        String sql = "UPDATE courses SET seats_available = seats_available - 1 WHERE id = ? AND seats_available > 0";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            return stmt.executeUpdate() > 0;
        }
    }

    private Course mapRow(ResultSet rs) throws SQLException {
        return new Course(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("category"),
            rs.getString("instructor_name"),
            rs.getInt("lessons_count"),
            rs.getDouble("rating"),
            rs.getInt("seats_available"),
            rs.getString("banner_theme")
        );
    }
}