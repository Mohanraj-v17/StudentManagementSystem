import java.util.Scanner;
import model.Student;
import service.StudentManager;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student student = new Student(
                studentId, name, age, department, email, marks);

        StudentManager manager = new StudentManager();
        manager.addStudent(student);
        manager.viewStudents();
        System.out.print("Enter Student ID to update: ");
        int updateId = sc.nextInt();

        System.out.print("Enter new marks: ");
        double newMarks = sc.nextDouble();

        manager.updateStudent(updateId, newMarks);
        manager.viewStudents();
        System.out.print("Enter Student ID to delete: ");
        int deleteId = sc.nextInt();

        manager.deleteStudent(deleteId);
        manager.viewStudents();

        System.out.print("Enter Student ID to Search: ");
        int searchId = sc.nextInt();

        manager.searchStudent(searchId);
        manager.viewStudents();


    }

}
