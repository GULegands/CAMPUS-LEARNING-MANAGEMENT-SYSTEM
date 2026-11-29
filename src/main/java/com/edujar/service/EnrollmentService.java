package com.edujar.service;

import com.edujar.dao.EnrollmentDao;
import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Enrollment;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;

public class EnrollmentService {
    private static final EnrollmentService INSTANCE = new EnrollmentService();
    private final EnrollmentDao enrollmentDao = new EnrollmentDao();
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    private final ConcurrentHashMap<Integer, ReentrantLock> courseLocks = new ConcurrentHashMap<>();

    private EnrollmentService() {
    }

    public static EnrollmentService getInstance() {
        return INSTANCE;
    }

    public Future<Enrollment> submitEnrollmentAsync(int userId, int courseId) {
        return executor.submit(() -> enrollSynchronized(userId, courseId));
    }

    public Enrollment enrollSynchronized(int userId, int courseId) throws CoursePlatformException {
        ReentrantLock lock = courseLocks.computeIfAbsent(courseId, k -> new ReentrantLock());
        lock.lock();
        try {
            return enrollmentDao.enrollStudent(userId, courseId);
        } finally {
            lock.unlock();
        }
    }
}