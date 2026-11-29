package com.edujar.model;

import java.time.Instant;

public class Enrollment {
    private final int id;
    private final int userId;
    private final int courseId;
    private final Instant enrolledAt;

    public Enrollment(int id, int userId, int courseId, Instant enrolledAt) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getCourseId() { return courseId; }
    public Instant getEnrolledAt() { return enrolledAt; }
}