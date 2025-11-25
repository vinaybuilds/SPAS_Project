package service;

import model.Course;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CourseService {
    private final Map<String, Course> courses = new HashMap<>();

    public void addCourse(String code, String title, int credits) {
        courses.put(code, new Course(code, title, credits));
    }

    public Course getCourse(String code) {
        return courses.get(code);
    }

    public Collection<Course> getAllCourses() {
        return courses.values();
    }
}
