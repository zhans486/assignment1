# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a simple Student Management System developed in Java. It stores student information, manages course enrollment, and performs calculations using arrays of objects.

The project demonstrates Java fundamentals and object-oriented programming concepts, including variables, conditions, loops, arrays, classes, objects, constructors, methods, encapsulation, and composition.

## B. Class Descriptions

### Student class

The `Student` class represents one student. It contains five private fields:

- `name` — the student's full name.
- `id` — the student's unique ID.
- `major` — the student's academic program.
- `gpa` — the student's GPA.
- `credits` — the total number of earned credits.

The constructor accepts the student's name, ID, and major. It initializes GPA and credits to `0`.

Getters provide controlled access to the private fields. Setters validate data before changing it. The `addCredits()` method increases earned credits, `updateGPA()` changes GPA, `isHonors()` checks whether GPA is at least 3.5, and `toString()` returns a readable description of the student.

### Course class

The `Course` class represents a course. It stores the course name, instructor, and an array of `Student` objects.

The constructor receives the course name, instructor, and array size. `addStudent()` inserts a student at a specified index. `courseAverageGPA()` calculates the average GPA of students currently in the array. `highestCreditStudent()` returns the student with the greatest number of credits. `toString()` returns a short course summary.

**Composition relationship:** A Course object contains an array of Student object references. This demonstrates a has-a relationship between Course and Student.

### Main class

`Main` contains the `main()` method, which runs the program. It creates five Student objects, updates their GPAs and credits, prints their information, creates a Course, and adds all five students to it.

It also contains three static array-processing methods:

- `getTopStudent(Student[] arr)` — returns the student with the highest GPA.
- `countHonors(Student[] arr)` — counts students whose GPA is at least 3.5.
- `totalCredits(Student[] arr)` — calculates the total earned credits.


## D. Screenshots

saved in docs folder

## E. Reflection

While working on this project, I learned how to organize a Java program using classes and objects. I practiced creating constructors, private fields, getters and setters, and methods. I also learned how arrays can store multiple objects and how loops can be used to process those objects.

One challenge was working with an array of Student objects inside the Course class and making sure that empty array positions were handled correctly. Encapsulation helped protect the data because fields are private and changes are made through methods that validate input. Overall, this assignment helped me understand how object-oriented programming makes a program more organized and easier to maintain.

## Project Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```
