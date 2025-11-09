package org.example.lms.models;

import java.util.ArrayList;
import java.util.List;

public class CourseRegistration {
    private Student student;
    private Course course;
    private List<TestResult> testResults;
    private boolean completed;

    public CourseRegistration(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.testResults = new ArrayList<>();
        this.completed = false;
    }

    // Getters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public List<TestResult> getTestResults() { return testResults; }
    public boolean isCompleted() { return completed; }

    public void addTestResult(TestResult result) {
        testResults.add(result);
        checkCourseCompletion();
    }

    private void checkCourseCompletion() {
        long passedTests = testResults.stream()
                .filter(TestResult::isPassed)
                .count();
        this.completed = (passedTests == course.getTests().size());
    }
}