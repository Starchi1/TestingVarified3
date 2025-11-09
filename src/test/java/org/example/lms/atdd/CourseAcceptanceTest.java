package org.example.lms.atdd;

import org.example.lms.models.*;
import org.example.lms.services.CourseService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseAcceptanceTest {

    @Test
    void testStudentCompletesCourseSuccessfully() {
        // Given: студент и курс с тестами
        CourseService courseService = new CourseService();
        Student student = new Student("S001", "Alice Smith", "alice@example.com");
        Course course = new Course("C001", "Web Development", "Learn web technologies");

        CourseTest htmlTest = new CourseTest("T001", "HTML Basics", 100, 60);
        CourseTest cssTest = new CourseTest("T002", "CSS Fundamentals", 100, 60);
        CourseTest jsTest = new CourseTest("T003", "JavaScript", 100, 60);

        course.addTest(htmlTest);
        course.addTest(cssTest);
        course.addTest(jsTest);

        // When: студент регистрируется на курс
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);

        // And: проходит все тесты успешно
        courseService.submitTestResult(registration, htmlTest, 85);
        courseService.submitTestResult(registration, cssTest, 75);
        courseService.submitTestResult(registration, jsTest, 90);

        // Then: курс должен быть завершен
        assertTrue(registration.isCompleted());
        assertEquals(100.0, courseService.calculateProgress(registration));

        // And: все тесты должны быть сданы
        assertEquals(3, registration.getTestResults().size());
        assertTrue(registration.getTestResults().stream().allMatch(TestResult::isPassed));
    }

    @Test
    void testStudentFailsSomeTests() {
        // Given: студент и курс
        CourseService courseService = new CourseService();
        Student student = new Student("S002", "Bob Johnson", "bob@example.com");
        Course course = new Course("C002", "Mathematics", "Learn math basics");

        CourseTest algebraTest = new CourseTest("T001", "Algebra", 100, 60);
        CourseTest geometryTest = new CourseTest("T002", "Geometry", 100, 60);

        course.addTest(algebraTest);
        course.addTest(geometryTest);

        // When: студент регистрируется и сдает тесты с разными результатами
        CourseRegistration registration = courseService.registerStudentForCourse(student, course);
        courseService.submitTestResult(registration, algebraTest, 75); // passed
        courseService.submitTestResult(registration, geometryTest, 55); // failed

        // Then: курс не должен быть завершен
        assertFalse(registration.isCompleted());

        // And: прогресс должен быть 100% (все тесты пройдены, но не все сданы)
        assertEquals(100.0, courseService.calculateProgress(registration));

        // And: только один тест сдан успешно
        long passedCount = registration.getTestResults().stream()
                .filter(TestResult::isPassed)
                .count();
        assertEquals(1, passedCount);
    }
}