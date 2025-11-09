package org.example.lms.bdd;

import org.example.lms.models.*;
import org.example.lms.services.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentProgressBehaviorTest {

    private CourseService courseService;
    private Student student;
    private Course course;
    private CourseTest test;
    private CourseRegistration registration;

    @BeforeEach
    void setUp() {
        courseService = new CourseService();
        student = new Student("S003", "Carol Davis", "carol@example.com");
        course = new Course("C003", "Database Systems", "Learn SQL and databases");
        test = new CourseTest("T001", "SQL Basics", 100, 60);
        course.addTest(test);
        registration = courseService.registerStudentForCourse(student, course);
    }

    @Test
    void testStudentTakesTestAndResultIsSaved() {
        // Given: студент зарегистрирован на курс
        assertNotNull(registration);
        assertEquals(student, registration.getStudent());
        assertEquals(course, registration.getCourse());

        // When: проходит тест
        TestResult result = courseService.submitTestResult(registration, test, 80);

        // Then: результат сохраняется
        assertNotNull(result);
        assertEquals(80, result.getScore());
        assertTrue(result.isPassed());

        // And: результат доступен в регистрации
        assertEquals(1, registration.getTestResults().size());
        assertEquals(result, registration.getTestResults().get(0));

        // And: прогресс обновляется
        assertEquals(100.0, courseService.calculateProgress(registration));
    }
}