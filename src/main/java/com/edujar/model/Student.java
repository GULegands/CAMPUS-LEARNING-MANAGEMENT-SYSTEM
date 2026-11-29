package com.edujar.model;

public class Student extends User {
    private int completedCourses;

    public Student(int id, String fullName, String email, int completedCourses) {
        super(id, fullName, email, "STUDENT");
        this.completedCourses = completedCourses;
    }

    @Override
    public String getDashboardSummary() {
        return "Student Portal — " + getFullName() + " (" + completedCourses + " completed)";
    }

    public int getCompletedCourses() { return completedCourses; }
}