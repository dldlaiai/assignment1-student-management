# assignment1-student-management
Assignment 1: Object-Oriented Student Management System
# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a Java-based **Student Management System** developed to demonstrate core Object-Oriented Programming (OOP) principles. The program models students and academic courses, manages student records (GPA, earned credits, honors status), and performs analytical operations across arrays of objects.

It integrates foundational Java concepts—such as primitive data types, arrays, loops, and conditional statements—with OOP paradigms including **encapsulation**, **data hiding**, **constructors**, and **composition** (`Course` containing an array of `Student` objects).

## B. Class Descriptions
### 1. `Student` Class
* **Private Fields:** `name` (String), `id` (String), `major` (String), `gpa` (double), and `credits` (int). All fields are `private` to enforce data hiding.
* **Constructor:** Accepts `name`, `id`, and `major`, initializing `gpa` to `0.0` and `credits` to `0`.
* **Methods:** 
  * Getters and setters with input validation (e.g., GPA restricted to `0.0 - 4.0`).
  * `addCredits(int c)`: Safely increments earned credits.
  * `updateGPA(double newGPA)`: Updates the student's current GPA.
  * `isHonors()`: Returns `true` if `gpa >= 3.5`.
  * `toString()`: Returns a formatted summary of the student's attributes.

### 2. `Course` Class
* **Private Fields:** `courseName` (String), `instructor` (String), and `students[]` (array of `Student` objects).
* **Composition Relationship:** Implements a *"has-a"* relationship where a `Course` manages a fixed-size collection of `Student` instances.
* **Methods:**
  * `addStudent(Student s, int index)`: Inserts a `Student` object at a specified index with bounds checking.
  * `courseAverageGPA()`: Iterates through enrolled students to calculate the mean GPA.
  * `highestCreditStudent()`: Identifies and returns the `Student` with the highest number of earned credits.
  * `toString()`: Summarizes course details, enrollment count, and average GPA.

## C. Instructions to Compile and Run
Open your terminal, navigate to the `src/` directory, and execute the following commands:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/123.jpg)

## E. Reflection Section
Through this assignment, I learned how to structure a multi-class Java application using proper encapsulation and composition. Working with arrays of objects required careful handling of `null` references and index boundaries, which reinforced the importance of defensive programming and input validation inside setters and helper methods.

The main challenge was ensuring that array calculations in both `Course` and `Main` safely skipped uninitialized slots without throwing a `NullPointerException`. Applying OOP principles made the code much cleaner and easier to maintain—keeping validation logic inside `Student` prevented invalid data from propagating into course-level statistics.
