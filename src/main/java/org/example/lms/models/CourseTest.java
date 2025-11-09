package org.example.lms.models;

public class CourseTest {
    private String id;
    private String title;
    private int maxScore;
    private int passingScore;

    public CourseTest(String id, String title, int maxScore, int passingScore) {
        this.id = id;
        this.title = title;
        this.maxScore = maxScore;
        this.passingScore = passingScore;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getMaxScore() { return maxScore; }
    public int getPassingScore() { return passingScore; }
}