package com.klu;

public class Course {

    private String courseName;
    private int duration;

    // Constructor
    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Course Name: " + courseName + ", Duration: " + duration + " months";
    }
}