package model;

public class Enrollment {
    private final String regNo;
    private final String courseCode;
    private double marks;

    public Enrollment(String regNo, String courseCode, double marks) {
        this.regNo = regNo;
        this.courseCode = courseCode;
        this.marks = marks;
    }

    public String getRegNo() {
        return regNo;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) return "S";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        if (marks >= 40) return "E";
        return "F";
    }

    public double getGradePoint() {
        switch (getGrade()) {
            case "S": return 10;
            case "A": return 9;
            case "B": return 8;
            case "C": return 7;
            case "D": return 6;
            case "E": return 5;
            default: return 0;
        }
    }
}
