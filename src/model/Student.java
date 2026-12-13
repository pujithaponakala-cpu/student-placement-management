package model;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private String department;
    private double cgpa;

    public Student(int studentId, String name,
                   String email, String department, double cgpa) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.cgpa = cgpa;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);
    }
}