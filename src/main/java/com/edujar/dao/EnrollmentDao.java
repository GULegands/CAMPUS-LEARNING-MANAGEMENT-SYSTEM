package com.edujar.dao;

import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Enrollment;
import com.edujar.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentDao implements GenericDao<Enrollment, Integer> {
    private final CourseDao courseDao = new CourseDao();

    @Override
    public Optional<Enrollment> findById(Integer id) throws CoursePlatformException {
        String sql = "SELECT * FROM enrollments WHERE id = ?";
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
            throw new CoursePlatformException("Error fetching enrollment " + id, e);
        }
    }

    @Override
    public List<Enrollment> findAll() throws CoursePlatformException {
        String sql = "SELECT * FROM enrollments ORDER BY enrolled_at DESC";
        List<Enrollment> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new CoursePlatformException("Error fetching enrollments", e);
        }
    }

    @Override
    public Enrollment save(Enrollment entity) throws CoursePlatformException {
        return enrollStudent(entity.getUserId(), entity.getCourseId());
    }

    public Enrollment enrollStudent(int userId, int courseId) throws CoursePlatformException {
        String insertSql = "INSERT INTO enrollments (user_id, course_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (!courseDao.decrementSeat(conn, courseId)) {
                    conn.rollback();
                    throw new CoursePlatformException("No seats available for course ID " + courseId);
                }
                try (PreparedStatement stmt = conn.prepareStatement(insertSql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    stmt.setInt(1, userId);
                    stmt.setInt(2, courseId);
                    stmt.executeUpdate();
                    try (ResultSet keys = stmt.getGeneratedKeys()) {
                        int id = keys.next() ? keys.getInt(1) : 0;
                        conn.commit();
                        return new Enrollment(id, userId, courseId, Instant.now());
                    }
                }
            } catch (SQLException ex) {
                conn.rollback();
                throw new CoursePlatformException("Enrollment failed (possibly already enrolled)", ex);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new CoursePlatformException("Database transaction error during enrollment", e);
        }
    }

    private Enrollment mapRow(ResultSet rs) throws SQLException {
        Timestamp ts = rs.getTimestamp("enrolled_at");
        return new Enrollment(
            rs.getInt("id"),
            rs.getInt("user_id"),
            rs.getInt("course_id"),
            ts != null ? ts.toInstant() : Instant.now()
        );
    }
}