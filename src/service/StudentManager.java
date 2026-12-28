package service;

import java.util.ArrayList;
import model.Student;
import utils.FileManager;
import java.util.Iterator;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private FileManager fileManager = new FileManager();

    public StudentManager() {
        students.addAll(fileManager.loadStudents());
    }

    public void addStudent(Student student) {
        students.add(student);
        fileManager.saveStudent(student);
        System.out.println("Student added Successfully");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student student : students) {

            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Marks: " + student.getMarks());

            System.out.println("----------------------");
        }
    }

    public void updateStudent(int studentId, double newMarks) {

        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                student.setMarks(newMarks);
                fileManager.saveAllStudents(students);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");

    }

    public void deleteStudent(int studentId) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getStudentId() == studentId) {
                    iterator.remove();
                    fileManager.saveAllStudents(students);
                    System.out.println("Student deleted successfully!");
                    return;
               }
            }
        System.out.println("Student not found!");
       
    }

    public void searchStudent(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                System.out.println("Student Found!");
                System.out.println("Student ID: " + student.getStudentId());
                System.out.println("Name: " + student.getName());
                System.out.println("Age: " + student.getAge());
                System.out.println("Department: " + student.getDepartment());
                System.out.println("Email: " + student.getEmail());
                System.out.println("Marks: " + student.getMarks());

                return;
            }

        }
        System.out.println("Student not found!");

    }
}
