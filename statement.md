# Project Statement – Student Performance Analytics System (SPAS)

## Problem Statement
In many academic institutions, student marks and course-wise performance are managed in fragmented spreadsheets or manual records. This makes it difficult for faculty and administrators to quickly generate analytics such as GPA, pass percentage, or course-wise averages. There is a need for a simple, modular, and extensible system that captures student–course–marks relationships and produces meaningful performance reports.

## Scope of the Project
The scope of this project is limited to:
- Managing a list of students and courses.
- Enrolling students into courses with their obtained marks.
- Computing grades and GPA based on marks and course credits.
- Generating student-wise and course-wise performance reports.
The project uses an in-memory data store (Java collections) and a console-based interface. It can be later extended to include persistent storage (file/DB) and a graphical or web-based UI.

## Target Users
- Faculty members who want a quick way to view student performance.
- Academic coordinators who need course-wise performance summaries.
- Students who want to understand their GPA and grades across courses.

## High-Level Features
- Student management module
- Course management module
- Enrollment and marks management
- GPA computation for each student
- Course-level analytics (average marks, pass percentage)
- Input validation and basic error handling
