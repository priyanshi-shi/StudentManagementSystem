# Student Management System

A console-based CRUD application built using Core Java and JDBC, allowing users to manage student records stored in a MySQL database.

## Features
- Add a new student
- View all students
- Update student details
- Delete a student record

## Tech Stack
- **Language:** Java (Core Java, OOPs)
- **Database Connectivity:** JDBC
- **Database:** MySQL
- **IDE:** IntelliJ IDEA

## Concepts Used
- Object-Oriented Programming (classes, methods)
- JDBC (Connection, PreparedStatement, ResultSet, Statement)
- Exception Handling (try-catch-finally, SQLException)
- Menu-driven program using switch-case

## Database Setup
Run the following in MySQL before running the project:

```sql
CREATE DATABASE student_db;
USE student_db;
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    course VARCHAR(50),
    age INT
);
```

## How to Run
1. Clone this repository
2. Open the project in IntelliJ IDEA
3. Add the MySQL Connector/J jar to the project libraries
4. Update the database credentials in `StudentManagement.java`:
   ```java
   static final String URL = "jdbc:mysql://localhost:3306/student_db";
   static final String USER = "root";
   static final String PASSWORD = "your_password";
   ```
5. Run `StudentManagement.java`

## Sample Menu
```
---------- STUDENT MANAGEMENT SYSTEM-------
1. Add Student
2. View All Student
3. Update Student
4. Delete Student
5. Exit
```

## Future Improvements
- Add a GUI using Java Swing
- Convert to a full-stack application using Spring Boot and React
