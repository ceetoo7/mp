package com.chandan.lab;

public class Student {
    private int roll;
    private String name;
    private String batch;
    private String course;

    public Student(int roll, String name, String batch, String course) {
        this.roll = roll;
        this.name = name;
        this.batch = batch;
        this.course = course;
    }

    public int getRoll() { return roll; }
    public String getName() { return name; }
    public String getBatch() { return batch; }
    public String getCourse() { return course; }
}
