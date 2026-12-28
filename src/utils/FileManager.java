package utils;

import java.io.FileWriter;
import java.io.FileReader;
import model.Student;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public void saveStudent(Student student) {

        try {

            FileWriter fileWriter = new FileWriter("data/students.txt", true);
            BufferedWriter writer = new BufferedWriter(fileWriter);

            writer.write(
                    student.getStudentId() + "," +
                            student.getName() + "," +
                            student.getAge() + "," +
                            student.getDepartment() + "," +
                            student.getEmail() + "," +
                            student.getMarks());
            writer.newLine();
            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }

    public void saveAllStudents(ArrayList<Student> students) {
        try {
            FileWriter fileWriter = new FileWriter("data/students.txt");
            BufferedWriter writer = new BufferedWriter(fileWriter);
            for (Student student : students) {
                writer.write(
                        student.getStudentId() + "," +
                                student.getName() + "," +
                                student.getAge() + "," +
                                student.getDepartment() + "," +
                                student.getEmail() + "," +
                                student.getMarks());
                                writer.newLine();
                
            }
            
            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }

    }

    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {
            FileReader fileReader = new FileReader("data/students.txt");
            BufferedReader reader = new BufferedReader(fileReader);

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int studentId = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String department = data[3];
                String email = data[4];
                double marks = Double.parseDouble(data[5]);
                Student student = new Student(
                        studentId,
                        name,
                        age,
                        department,
                        email,
                        marks);
                students.add(student);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;

    }

}
