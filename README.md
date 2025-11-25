# Student Performance Analytics System (SPAS)

## Overview
The Student Performance Analytics System (SPAS) is a console-based Java application that helps institutions manage and analyze student performance across multiple courses. It allows faculty or administrators to maintain student records, enroll students in courses, store marks, and generate analytical reports (GPA, average marks, pass percentage).

The project is designed as part of the flipped course "Build Your Own Project" initiative and aligns with the typical syllabus of a Programming in Java / Object-Oriented Programming course.

## Features
- Student management (add and view students)
- Course management (add and view courses)
- Enrollment management (map students to courses with marks)
- Grade and GPA calculation per student
- Course-wise analytics (average marks, pass percentage)
- Simple text-based user interface with robust input validation

## Technologies / Tools Used
- Java SE (JDK 17 or above recommended)
- Object-Oriented Programming (classes, objects, packages)
- Collections Framework (List, Map)
- Git & GitHub for version control and hosting

## How to Run

1. Clone the repository:
   ```bash
   git clone <your-github-repo-url>.git
   cd SPAS_Project
   ```

2. Compile the source code:
   ```bash
   cd src
   javac main/App.java model/*.java service/*.java util/*.java
   ```

3. Run the application:
   ```bash
   java main.App
   ```

## Testing Instructions
- Use the main menu to:
  - Add new students and courses.
  - Enroll students in specific courses with marks.
  - Update marks for any enrollment.
  - Generate student-wise and course-wise reports.
- Test boundary conditions such as:
  - Invalid inputs (strings instead of numbers)
  - Marks out of range (negative or > 100)
  - Non-existent registration numbers or course codes

## Screenshots
(Attach CLI screenshots of:
- Main menu
- Sample student report
- Sample course-level analytics)
