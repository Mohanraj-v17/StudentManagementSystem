package model;

public class Student {

    private int studentId;
    private String name;
    private int age;
    private String department;
    private String email;
    private double marks;

    public Student(int studentId, String name, int age,  String department, String email, double marks){

        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.email = email;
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

    public String getDepartment() {
    return department;
    }

    public String getEmail() {
    return email;
    }

    public double getMarks() {
    return marks;
    }

    // Setters

    public void setName(String name) {
    this.name = name;
    }

    public void setAge(int age) {

    if (age > 0 && age <= 100) {
        this.age = age;
    } else {
        System.out.println("Invalid age");
    }
}

    public void setDepartment(String department) {
    this.department = department;
    }

    public void setEmail(String email) {
    this.email = email;
    }

    public void setMarks(double marks) {
    this.marks = marks;
    }

    }


