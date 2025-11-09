package org.example.lms.models;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String id;
    private String name;
    private String email;
    private List<CourseRegistration> registrations;

    public Student(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.registrations = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<CourseRegistration> getRegistrations() { return registrations; }

    public void registerForCourse(Course course) {
        CourseRegistration registration = new CourseRegistration(this, course);
        registrations.add(registration);
    }
}