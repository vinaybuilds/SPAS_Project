package main;

import model.Student;
import model.Course;
import model.Enrollment;
import service.StudentService;
import service.CourseService;
import service.ReportService;
import util.InputUtil;

import java.util.Scanner;

public class App {
    private final StudentService studentService;
    private final CourseService courseService;
    private final ReportService reportService;
    private final Scanner scanner;

    public App() {
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.reportService = new ReportService(studentService, courseService);
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        App app = new App();
        app.seedSampleData();
        app.run();
    }

    private void run() {
        int choice;
        do {
            printMenu();
            choice = InputUtil.readInt(scanner, "Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addCourse();
                case 3 -> enrollStudent();
                case 4 -> updateMarks();
                case 5 -> reportForStudent();
                case 6 -> reportForCourse();
                case 0 -> System.out.println("Exiting Student Performance Analytics System. Goodbye!");
                default -> System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);
    }

    private void printMenu() {
        System.out.println("\n==== Student Performance Analytics System ====");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student In Course");
        System.out.println("4. Update Marks");
        System.out.println("5. Generate Report For Student");
        System.out.println("6. Generate Report For Course");
        System.out.println("0. Exit");
    }

    private void addStudent() {
        System.out.println("\n-- Add Student --");
        String regNo = InputUtil.readNonEmptyString(scanner, "Enter registration number: ");
        String name = InputUtil.readNonEmptyString(scanner, "Enter student name: ");
        studentService.addStudent(regNo, name);
        System.out.println("Student added successfully.");
    }

    private void addCourse() {
        System.out.println("\n-- Add Course --");
        String code = InputUtil.readNonEmptyString(scanner, "Enter course code: ");
        String title = InputUtil.readNonEmptyString(scanner, "Enter course title: ");
        int credits = InputUtil.readInt(scanner, "Enter course credits (1-5): ");
        courseService.addCourse(code, title, credits);
        System.out.println("Course added successfully.");
    }

    private void enrollStudent() {
        System.out.println("\n-- Enroll Student In Course --");
        String regNo = InputUtil.readNonEmptyString(scanner, "Enter registration number: ");
        String courseCode = InputUtil.readNonEmptyString(scanner, "Enter course code: ");
        double marks = InputUtil.readDouble(scanner, "Enter marks (0-100): ");
        reportService.enrollStudent(regNo, courseCode, marks);
        System.out.println("Enrollment created successfully.");
    }

    private void updateMarks() {
        System.out.println("\n-- Update Marks --");
        String regNo = InputUtil.readNonEmptyString(scanner, "Enter registration number: ");
        String courseCode = InputUtil.readNonEmptyString(scanner, "Enter course code: ");
        double marks = InputUtil.readDouble(scanner, "Enter new marks (0-100): ");
        reportService.updateMarks(regNo, courseCode, marks);
        System.out.println("Marks updated successfully.");
    }

    private void reportForStudent() {
        System.out.println("\n-- Report For Student --");
        String regNo = InputUtil.readNonEmptyString(scanner, "Enter registration number: ");
        reportService.printReportForStudent(regNo);
    }

    private void reportForCourse() {
        System.out.println("\n-- Report For Course --");
        String courseCode = InputUtil.readNonEmptyString(scanner, "Enter course code: ");
        reportService.printReportForCourse(courseCode);
    }

    private void seedSampleData() {
        // Seed some base data to make demo easier
        studentService.addStudent("22BAC10001", "Sample Student One");
        studentService.addStudent("22BAC10002", "Sample Student Two");

        courseService.addCourse("CSE2006", "Programming in Java", 3);
        courseService.addCourse("MAT2003", "Applied Linear Algebra", 4);

        reportService.enrollStudent("22BAC10001", "CSE2006", 82.5);
        reportService.enrollStudent("22BAC10001", "MAT2003", 77.0);
        reportService.enrollStudent("22BAC10002", "CSE2006", 68.0);
    }
}
