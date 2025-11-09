package org.example.lms.tdd;

import org.example.lms.models.*;
import org.example.lms.services.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseServiceTest {

    private CourseService courseService;
    private Student student;
    private Course course;
    private CourseTest test;

    @BeforeEach
    void setUp() {
        courseService = new CourseService();
        student = new Student("S001", "John Doe", "john@example.com");
        course = new Course("C001", "Java Programming", "Learn Java basics");
        test = new CourseTest("T001", "Final Exam", 100, 60);
        course.addTest(test);
    }

    @Test
    void testRegisterStudentForCourse() {
        // When
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);

        // Then
        assertNotNull(registration);
        assertEquals(student, registration.getStudent());
        assertEquals(course, registration.getCourse());
        assertEquals(1, student.getRegistrations().size());
    }

    @Test
    void testRegisterStudentForCourse_NullParameters() {
        assertThrows(IllegalArgumentException.class, () -> {
            courseService.registerStudentForCourse(null, course);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            courseService.registerStudentForCourse(student, null);
        });
    }

    @Test
    void testSubmitTestResult() {
        // Given
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);

        // When
        TestResult result = courseService.submitTestResult(registration, test, 75);

        // Then
        assertNotNull(result);
        assertEquals(75, result.getScore());
        assertTrue(result.isPassed());
        assertEquals(1, registration.getTestResults().size());
    }

    @Test
    void testSubmitTestResult_InvalidScore() {
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);

        assertThrows(IllegalArgumentException.class, () -> {
            courseService.submitTestResult(registration, test, -5);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            courseService.submitTestResult(registration, test, 150);
        });
    }

    @Test
    void testCalculateProgress() {
        // Given
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);

        // When - no tests taken
        double initialProgress = courseService.calculateProgress(registration);

        // Then
        assertEquals(0.0, initialProgress);

        // When - one test taken
        courseService.submitTestResult(registration, test, 75);
        double progressAfterTest = courseService.calculateProgress(registration);

        // Then
        assertEquals(100.0, progressAfterTest);
    }
}