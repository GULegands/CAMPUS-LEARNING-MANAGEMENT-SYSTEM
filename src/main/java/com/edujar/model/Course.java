package com.edujar.model;

public class Course {
    private int id;
    private String title;
    private String category;
    private String instructorName;
    private int lessonsCount;
    private double rating;
    private int seatsAvailable;
    private String bannerTheme;

    public Course(int id, String title, String category, String instructorName,
                  int lessonsCount, double rating, int seatsAvailable, String bannerTheme) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.instructorName = instructorName;
        this.lessonsCount = lessonsCount;
        this.rating = rating;
        this.seatsAvailable = seatsAvailable;
        this.bannerTheme = bannerTheme;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getInstructorName() { return instructorName; }
    public int getLessonsCount() { return lessonsCount; }
    public double getRating() { return rating; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public String getBannerTheme() { return bannerTheme; }
}