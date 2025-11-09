package org.example.lms;

import org.example.lms.models.*;
import org.example.lms.services.CourseService;

public class Main {
    public static void main(String[] args) {
        // SDD: Пример использования системы
        CourseService courseService = new CourseService();

        // Создание студентов
        Student student1 = new Student("S001", "Иван Петров", "ivan@example.com");
        Student student2 = new Student("S002", "Мария Сидорова", "maria@example.com");

        // Создание курса
        Course javaCourse = new Course("C001", "Java Programming",
                "Основы программирования на Java");

        // Создание тестов
        CourseTest basicTest = new CourseTest("T001", "Основы Java", 100, 60);
        CourseTest oopTest = new CourseTest("T002", "ООП в Java", 100, 70);
        CourseTest collectionsTest = new CourseTest("T003", "Коллекции Java", 100, 65);

        javaCourse.addTest(basicTest);
        javaCourse.addTest(oopTest);
        javaCourse.addTest(collectionsTest);

        // Регистрация студентов
        CourseRegistration reg1 = courseService.registerStudentForCourse(student1, javaCourse);
        CourseRegistration reg2 = courseService.registerStudentForCourse(student2, javaCourse);

        // Сдача тестов студентом 1
        courseService.submitTestResult(reg1, basicTest, 85);
        courseService.submitTestResult(reg1, oopTest, 75);
        courseService.submitTestResult(reg1, collectionsTest, 90);

        // Сдача тестов студентом 2
        courseService.submitTestResult(reg2, basicTest, 55);
        courseService.submitTestResult(reg2, oopTest, 80);

        // Вывод результатов
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ КУРСАМИ ===");
        System.out.println("Студент: " + student1.getName());
        System.out.println("Курс: " + javaCourse.getTitle());
        System.out.println("Прогресс: " + courseService.calculateProgress(reg1) + "%");
        System.out.println("Курс завершен: " + reg1.isCompleted());
        System.out.println("Сдано тестов: " +
                reg1.getTestResults().stream().filter(TestResult::isPassed).count() +
                " из " + javaCourse.getTests().size());

        System.out.println("\nСтудент: " + student2.getName());
        System.out.println("Прогресс: " + courseService.calculateProgress(reg2) + "%");
        System.out.println("Курс завершен: " + reg2.isCompleted());
    }
}