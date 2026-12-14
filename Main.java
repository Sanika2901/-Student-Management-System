package com.sanika.studentmanagement;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 0 -> {
                        running = false;
                        System.out.println("Exiting. Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
                System.out.println("Check that MySQL is running and your DB settings are correct.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        String name = readRequired("Full name: ");
        String email = readRequired("Email: ");
        String course = readRequired("Course: ");
        int age = readPositiveInt("Age: ");
        studentDAO.addStudent(name, email, course, age);
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.printf("%-5s %-22s %-28s %-18s %-5s%n", "ID", "NAME", "EMAIL", "COURSE", "AGE");
        for (Student s : students) {
            System.out.printf("%-5d %-22s %-28s %-18s %-5d%n",
                    s.getId(), s.getFullName(), s.getEmail(), s.getCourse(), s.getAge());
        }
    }

    private static void searchStudent() throws SQLException {
        int id = readPositiveInt("Student ID: ");
        Student s = studentDAO.findStudentById(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            printStudent(s);
        }
    }

    private static void updateStudent() throws SQLException {
        int id = readPositiveInt("Student ID to update: ");
        Student existing = studentDAO.findStudentById(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readRequired("New full name: ");
        String email = readRequired("New email: ");
        String course = readRequired("New course: ");
        int age = readPositiveInt("New age: ");
        boolean updated = studentDAO.updateStudent(id, name, email, course, age);
        System.out.println(updated ? "Student updated successfully." : "No record updated.");
    }

    private static void deleteStudent() throws SQLException {
        int id = readPositiveInt("Student ID to delete: ");
        boolean deleted = studentDAO.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "Student not found.");
    }

    private static void printStudent(Student s) {
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getFullName());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Course: " + s.getCourse());
        System.out.println("Age: " + s.getAge());
    }

    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Enter a number greater than zero.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
