package org.example.lms.models;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String id;
    private String title;
    private String description;
    private List<CourseTest> tests;

    public Course(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tests = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public List<CourseTest> getTests() { return tests; }

    public void addTest(CourseTest test) {
        tests.add(test);
    }
}