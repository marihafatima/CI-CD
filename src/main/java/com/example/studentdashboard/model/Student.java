package com.example.studentdashboard.model;

public class Student {
    private final long id;
    private final String name;
    private final String email;
    private final String course;

    public Student(long id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
}
