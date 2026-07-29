package com.example.gradebook_restapi;

public class Course {
    private String courseCode; // e.g., CS201
    private String title;      // e.g., Data Structures
    private int creditHours;   // e.g., 3 or 4

    // Constructor to initialize a Course object
    public Course(String courseCode, String title, int creditHours) {
        setCourseCode(courseCode);
        setTitle(title);
        setCreditHours(creditHours);
    }

    // Getters and setters for the Course class

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("courseCode cannot be null or empty");
        }
        this.courseCode = courseCode.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = (title == null) ? "" : title.trim();
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours <= 0) throw new IllegalArgumentException("creditHours must be positive");
        this.creditHours = creditHours;
    }
    // Override the toString method to provide a string representation of the Course object
    @Override
    public String toString() {
        return String.format("%s - %s (%dcr)", courseCode, title, creditHours);
    }


    
}
