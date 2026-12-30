package model;

import java.time.LocalDate;

public class Student {

    private int studentId;
    private String name;
    private int age;
    private LocalDate dob;
    private String department;
    private String email;
    private String phoneNumber;
    private double marks;

    // Constructor
    public Student(int studentId, String name, int age, LocalDate dob,
            String department, String email, String phoneNumber, double marks) {

        this.studentId = studentId;

        if (!setName(name)) {
            throw new IllegalArgumentException(
                    "Invalid name! Only letters are allowed.");
        }

        if (age <= 0 || age > 100) {
            throw new IllegalArgumentException(
                    "Invalid age! Enter age between 1 and 100.");
        }
        this.age = age;

        if (!setDob(dob)) {
            throw new IllegalArgumentException(
                    "Invalid DOB! Future dates are not allowed.");
        }

        if (!setDepartment(department)) {
            throw new IllegalArgumentException(
                    "Invalid department! Only letters are allowed.");
        }

        if (!setEmail(email)) {
            throw new IllegalArgumentException("Invalid email format!");
        }

        if (!setPhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException(
                    "Invalid phone number! Enter 10 digits starting with 6-9.");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Invalid marks! Enter marks between 0 and 100.");
        }
        this.marks = marks;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getMarks() {
        return marks;
    }

    // Setters
    public boolean setName(String name) {
        if (name != null && name.matches("[a-zA-Z ]+")) {
            this.name = name;
            return true;
        }
        return false;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 100) {
            this.age = age;
        } else {
            System.out.println(
                    "Invalid age! Enter age between 1 and 100.");
        }
    }

    public boolean setDob(LocalDate dob) {
        if (dob != null && !dob.isAfter(LocalDate.now())) {
            this.dob = dob;
            return true;
        }
        return false;
    }

    public boolean setDepartment(String department) {
        if (department != null && department.matches("[a-zA-Z ]+")) {
            this.department = department;
            return true;
        }
        return false;
    }

    public boolean setEmail(String email) {
        if (email != null &&
                email.matches("[a-z][a-z0-9]*@[a-z]+\\.[a-z]{2,}")) {
            this.email = email;
            return true;
        }
        return false;
    }

    public boolean setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null &&
                phoneNumber.matches("[6-9][0-9]{9}")) {
            this.phoneNumber = phoneNumber;
            return true;
        }
        return false;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println(
                    "Invalid marks! Enter marks between 0 and 100.");
        }
    }
}