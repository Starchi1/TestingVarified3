package org.example.lms.models;

public class TestResult {
    private CourseTest test;
    private int score;
    private boolean passed;

    public TestResult(CourseTest test, int score) {
        this.test = test;
        this.score = score;
        this.passed = score >= test.getPassingScore();
    }

    // Getters
    public CourseTest getTest() { return test; }
    public int getScore() { return score; }
    public boolean isPassed() { return passed; }
}