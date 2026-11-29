package com.edujar.model;

public class Instructor extends User {
    private String specialization;

    public Instructor(int id, String fullName, String email, String specialization) {
        super(id, fullName, email, "INSTRUCTOR");
        this.specialization = specialization;
    }

    @Override
    public String getDashboardSummary() {
        return "Instructor Studio — " + getFullName() + " [" + specialization + "]";
    }

    public String getSpecialization() { return specialization; }
}