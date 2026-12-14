# -Student-Management-System
Java-based Student Management System using JDBC and MySQL with CRUD operations.

# Student Management System

A Java-based Student Management System that allows users to manage student records through a MySQL database. The application uses JDBC for database connectivity and supports CRUD (Create, Read, Update, Delete) operations.

## Project Overview

The Student Management System is a console-based application developed using Java, JDBC, and MySQL. It simplifies student record management by providing options to add, view, search, update, and delete student information.

## Technologies Used

- Java 17
- JDBC (Java Database Connectivity)
- MySQL
- Maven
- IntelliJ IDEA

## Features

- Add new student records
- View all registered students
- Search students using Student ID
- Update existing student details
- Delete student records
- Input validation
- Secure database queries using PreparedStatement
- Automatic database resource management

## Project Structure

```text
StudentManagementSystem/
│
├── database/
│   └── schema.sql
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── sanika/
│                   └── studentmanagement/
│                       ├── DBConnection.java
│                       ├── Main.java
│                       ├── Student.java
│                       └── StudentDAO.java
│
├── pom.xml
└── README.md
```

## Database Setup

1. Open MySQL Workbench.
2. Execute the SQL script available in `database/schema.sql`.
3. The script creates the `student_management` database.
4. It also creates the `students` table.

## Database Configuration

Configure your MySQL credentials using environment variables.

```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

## How to Run

**Step 1:** Clone the repository.

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**Step 2:** Open the project in IntelliJ IDEA.

**Step 3:** Configure the MySQL database.

**Step 4:** Build the project.

```bash
mvn clean compile
```

**Step 5:** Run the application.

```bash
mvn exec:java -Dexec.mainClass="com.sanika.studentmanagement.Main"
```

## Application Menu

```text
=== Student Management System ===

1. Add student
2. View all students
3. Search student by ID
4. Update student
5. Delete student
0. Exit

Choose an option:
```

## Concepts Demonstrated

- Object-Oriented Programming (OOP)
- Java Classes and Objects
- JDBC Connectivity
- SQL Queries
- CRUD Operations
- Exception Handling
- PreparedStatement
- Database Management

## Future Enhancements

- Graphical User Interface using Java Swing
- Student attendance management
- Student marks management
- Advanced search and filtering
- Automated unit testing

## Author

**Sanika Kamble**

Computer Science and Engineering Graduate

- GitHub: https://github.com/Sanika2901
- LinkedIn: https://www.linkedin.com/in/sanika-kamble-827594273/

---

*This project was developed for learning and demonstrating Java application development and database connectivity.*
