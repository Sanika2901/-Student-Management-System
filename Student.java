package com.sanika.studentmanagement;

public class Student {
    private final int id;
    private final String fullName;
    private final String email;
    private final String course;
    private final int age;

    public Student(int id, String fullName, String email, String course, int age) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public int getAge() { return age; }
}
