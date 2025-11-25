package service;

import model.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class StudentService {
    private final Map<String, Student> students = new HashMap<>();

    public void addStudent(String regNo, String name) {
        students.put(regNo, new Student(regNo, name));
    }

    public Student getStudent(String regNo) {
        return students.get(regNo);
    }

    public Collection<Student> getAllStudents() {
        return students.values();
    }
}
