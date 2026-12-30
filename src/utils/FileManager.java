package utils;

import java.io.FileWriter;
import java.io.FileReader;
import model.Student;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FileManager {

    // Save one student
    public void saveStudent(Student student) {

        try {

            FileWriter fileWriter = new FileWriter("data/students.txt", true);
            BufferedWriter writer = new BufferedWriter(fileWriter);

            writer.write(
                    student.getStudentId() + "," +
                            student.getName() + "," +
                            student.getAge() + "," +
                            student.getDob() + "," +
                            student.getDepartment() + "," +
                            student.getEmail() + "," +
                            student.getPhoneNumber() + "," +
                            student.getMarks());

            writer.newLine();
            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }

    // Save all students
    public void saveAllStudents(ArrayList<Student> students) {

        try {

            FileWriter fileWriter = new FileWriter("data/students.txt");
            BufferedWriter writer = new BufferedWriter(fileWriter);

            for (Student student : students) {

                writer.write(
                        student.getStudentId() + "," +
                                student.getName() + "," +
                                student.getAge() + "," +
                                student.getDob() + "," +
                                student.getDepartment() + "," +
                                student.getEmail() + "," +
                                student.getPhoneNumber() + "," +
                                student.getMarks());

                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // Load students
    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {

            FileReader fileReader = new FileReader("data/students.txt");
            BufferedReader reader = new BufferedReader(fileReader);

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 8) {
                    System.out.println("Invalid student record skipped: " + line);
                    continue;
                }

                try {
                    int studentId = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    LocalDate dob = LocalDate.parse(data[3]);
                    String department = data[4];
                    String email = data[5];
                    String phoneNumber = data[6];
                    double marks = Double.parseDouble(data[7]);

                    Student student = new Student(
                            studentId,
                            name,
                            age,
                            dob,
                            department,
                            email,
                            phoneNumber,
                            marks);

                    boolean alreadyExists = false;

                    for (Student existingStudent : students) {

                        if (existingStudent.getStudentId() == studentId ||
                                existingStudent.getEmail().equals(email) ||
                                existingStudent.getPhoneNumber().equals(phoneNumber)) {

                            alreadyExists = true;
                            break;
                        }
                    }

                    if (!alreadyExists) {
                        students.add(student);
                    }

                }

                catch (IllegalArgumentException | DateTimeParseException e) {
                    System.out.println("Invalid student data skipped: " + line);
                }
            } 

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }
}