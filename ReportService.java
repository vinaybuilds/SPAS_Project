package service;

import model.Course;
import model.Enrollment;
import model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReportService {
    private final StudentService studentService;
    private final CourseService courseService;
    private final List<Enrollment> enrollments = new ArrayList<>();

    public ReportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(String regNo, String courseCode, double marks) {
        enrollments.add(new Enrollment(regNo, courseCode, marks));
    }

    public void updateMarks(String regNo, String courseCode, double marks) {
        for (Enrollment e : enrollments) {
            if (e.getRegNo().equals(regNo) && e.getCourseCode().equals(courseCode)) {
                e.setMarks(marks);
                return;
            }
        }
        enrollStudent(regNo, courseCode, marks);
    }

    public void printReportForStudent(String regNo) {
        Student student = studentService.getStudent(regNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        List<Enrollment> studentEnrollments = enrollments.stream()
                .filter(e -> e.getRegNo().equals(regNo))
                .collect(Collectors.toList());

        if (studentEnrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        System.out.println("\n=== Report For Student: " + student.getName() + " (" + student.getRegNo() + ") ===");
        double totalGradePoints = 0;
        int totalCredits = 0;

        for (Enrollment e : studentEnrollments) {
            Course course = courseService.getCourse(e.getCourseCode());
            if (course == null) continue;
            double gradePoint = e.getGradePoint();
            totalGradePoints += gradePoint * course.getCredits();
            totalCredits += course.getCredits();
            System.out.printf("Course: %s (%s), Marks: %.2f, Grade: %s%n",
                    course.getTitle(), course.getCode(), e.getMarks(), e.getGrade());
        }

        if (totalCredits > 0) {
            double gpa = totalGradePoints / totalCredits;
            System.out.printf("Computed GPA: %.2f%n", gpa);
        } else {
            System.out.println("Credits information is missing for the enrolled courses.");
        }
    }

    public void printReportForCourse(String courseCode) {
        Course course = courseService.getCourse(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        List<Enrollment> courseEnrollments = enrollments.stream()
                .filter(e -> e.getCourseCode().equals(courseCode))
                .collect(Collectors.toList());

        if (courseEnrollments.isEmpty()) {
            System.out.println("No enrollments found for this course.");
            return;
        }

        System.out.println("\n=== Report For Course: " + course.getTitle() + " (" + course.getCode() + ") ===");
        double totalMarks = 0;
        int count = 0;
        int passCount = 0;

        for (Enrollment e : courseEnrollments) {
            Student student = studentService.getStudent(e.getRegNo());
            String studentName = student != null ? student.getName() : "Unknown";
            System.out.printf("Student: %s (%s), Marks: %.2f, Grade: %s%n",
                    studentName, e.getRegNo(), e.getMarks(), e.getGrade());
            totalMarks += e.getMarks();
            count++;
            if (!e.getGrade().equals("F")) {
                passCount++;
            }
        }

        double avgMarks = totalMarks / count;
        double passPercentage = (passCount * 100.0) / count;
        System.out.printf("Average Marks: %.2f, Pass Percentage: %.2f%%%n", avgMarks, passPercentage);
    }
}
