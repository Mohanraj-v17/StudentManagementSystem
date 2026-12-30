package service;


import java.util.ArrayList;
import model.Student;
import utils.FileManager;
import java.util.Iterator;
import exceptions.StudentNotFoundException;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private FileManager fileManager = new FileManager();

    public StudentManager() {
        students.addAll(fileManager.loadStudents());
        fileManager.saveAllStudents(students);
    }

    public void addStudent(Student student) {

        // Check duplicate Student ID
        for (Student existingStudent : students) {
            if (existingStudent.getStudentId() == student.getStudentId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        // Check duplicate Email
        for (Student existingStudent : students) {
            if (existingStudent.getEmail().equals(student.getEmail())) {
                System.out.println("Email already exists!");
                return;
            }
        }

        // Check duplicate Phone Number
        for (Student existingStudent : students) {
            if (existingStudent.getPhoneNumber().equals(student.getPhoneNumber())) {
                System.out.println("Phone number already exists!");
                return;
            }
        }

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
            System.out.println("DOB: " + student.getDob());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Phone Number: " + student.getPhoneNumber());
            System.out.println("Marks: " + student.getMarks());

            System.out.println("----------------------");
        }
    }

    // Update Name
    public void updateName(int studentId, String newName)
            throws StudentNotFoundException {

        for (Student student : students) {

            if (student.getStudentId() == studentId) {

                if (!student.setName(newName)) {
                    System.out.println("Invalid name!");
                    return;
                }

                fileManager.saveAllStudents(students);
                System.out.println("Name updated successfully!");
                return;
            }
        }

        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update Age
    public void updateAge(int studentId, int newAge) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                if (newAge <= 0 || newAge > 100) {
                    System.out.println("Invalid age!");
                    return;
                }

                student.setAge(newAge);
                fileManager.saveAllStudents(students);
                System.out.println("Age updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update DOB
    public void updateDob(int studentId, java.time.LocalDate newDob) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                if (!student.setDob(newDob)) {
                    System.out.println("Invalid DOB!");
                    return;
                }

                fileManager.saveAllStudents(students);
                System.out.println("DOB updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update Department
    public void updateDepartment(int studentId, String newDepartment) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                if (!student.setDepartment(newDepartment)) {
                    System.out.println("Invalid department!");
                    return;
                }

                fileManager.saveAllStudents(students);
                System.out.println("Department updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update Email
    public void updateEmail(int studentId, String newEmail) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {

                if (!student.setEmail(newEmail)) {
                    System.out.println("Invalid email!");
                    return;
                }

                for (Student existingStudent : students) {
                    if (existingStudent != student &&
                            existingStudent.getEmail().equals(newEmail)) {
                        System.out.println("Email already exists!");
                        return;
                    }
                }

                fileManager.saveAllStudents(students);
                System.out.println("Email updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update Phone Number
    public void updatePhoneNumber(int studentId, String newPhoneNumber) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {

                if (!student.setPhoneNumber(newPhoneNumber)) {
                    System.out.println("Invalid phone number!");
                    return;
                }

                for (Student existingStudent : students) {
                    if (existingStudent != student &&
                            existingStudent.getPhoneNumber().equals(newPhoneNumber)) {
                        System.out.println("Phone number already exists!");
                        return;
                    }
                }

                fileManager.saveAllStudents(students);
                System.out.println("Phone number updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    // Update Marks
    public void updateMarks(int studentId, double newMarks) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {

                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid marks!");
                    return;
                }

                student.setMarks(newMarks);
                fileManager.saveAllStudents(students);
                System.out.println("Marks updated successfully!");
                return;
            }
        }
        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    public void deleteStudent(int studentId) throws StudentNotFoundException {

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

        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

    public void searchStudent(int studentId) throws StudentNotFoundException {

        for (Student student : students) {

            if (student.getStudentId() == studentId) {

                System.out.println("Student ID: " + student.getStudentId());
                System.out.println("Name: " + student.getName());
                System.out.println("Age: " + student.getAge());
                System.out.println("DOB: " + student.getDob());
                System.out.println("Department: " + student.getDepartment());
                System.out.println("Email: " + student.getEmail());
                System.out.println("Phone: " + student.getPhoneNumber());
                System.out.println("Marks: " + student.getMarks());

                return;
            }
        }

        throw new StudentNotFoundException(
                "Student ID " + studentId + " not found!");
    }

}
