package org.example.lms.services;

import org.example.lms.models.*;

public class CourseService {

    public CourseRegistration registerStudentForCourse(Student student, Course course) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Student and course cannot be null");
        }

        student.registerForCourse(course);
        return student.getRegistrations().stream()
                .filter(reg -> reg.getCourse().equals(course))
                .findFirst()
                .orElseThrow();
    }

    public TestResult submitTestResult(CourseRegistration registration, CourseTest test, int score) {
        if (registration == null || test == null) {
            throw new IllegalArgumentException("Registration and test cannot be null");
        }

        if (score < 0 || score > test.getMaxScore()) {
            throw new IllegalArgumentException("Invalid score");
        }

        TestResult result = new TestResult(test, score);
        registration.addTestResult(result);
        return result;
    }

    public double calculateProgress(CourseRegistration registration) {
        if (registration == null) {
            throw new IllegalArgumentException("Registration cannot be null");
        }

        int totalTests = registration.getCourse().getTests().size();
        if (totalTests == 0) return 0.0;

        long completedTests = registration.getTestResults().size();
        return (double) completedTests / totalTests * 100;
    }
}