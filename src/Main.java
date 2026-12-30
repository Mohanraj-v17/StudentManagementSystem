import java.util.Scanner;

import exceptions.StudentNotFoundException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import model.Student;
import service.StudentManager;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = readInt(sc);

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int studentId = readInt(sc);

                    System.out.print("Enter Name: ");
                    String name = readText(sc);

                    System.out.print("Enter Age: ");
                    int age = readInt(sc);

                    System.out.print("Enter DOB (yyyy-MM-dd): ");
                    LocalDate dob = readDate(sc);

                    System.out.print("Enter Department: ");
                    String department = readText(sc);

                    System.out.print("Enter Email: ");
                    String email = readEmail(sc);

                    System.out.print("Enter Phone Number: ");
                    String phoneNumber = readPhoneNumber(sc);

                    System.out.print("Enter Marks: ");
                    double marks = readDouble(sc);

                    try {

                        Student student = new Student(
                                studentId,
                                name,
                                age,
                                dob,
                                department,
                                email,
                                phoneNumber,
                                marks);

                        manager.addStudent(student);

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = readInt(sc);
                    

                    System.out.println("\n===== UPDATE STUDENT =====");
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Age");
                    System.out.println("3. Update DOB");
                    System.out.println("4. Update Department");
                    System.out.println("5. Update Email");
                    System.out.println("6. Update Phone Number");
                    System.out.println("7. Update Marks");
                    System.out.println("8. Back to Main Menu");

                    System.out.print("Enter your choice: ");
                    int updateChoice = readInt(sc);
                  

                    switch (updateChoice) {

                        case 1:
                            System.out.print("Enter new name: ");
                            String newName = readText(sc);
                            try {
                                manager.updateName(updateId, newName);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 2:
                            System.out.print("Enter new age: ");
                            int newAge = readInt(sc);
                            try {
                                manager.updateAge(updateId, newAge);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 3:
                            System.out.print("Enter new DOB (yyyy-MM-dd): ");
                            LocalDate newDob = readDate(sc);
                            try {
                                manager.updateDob(updateId, newDob);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 4:
                            System.out.print("Enter new department: ");
                            String newDepartment = readText(sc);
                            try {
                                manager.updateDepartment(updateId, newDepartment);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 5:
                            System.out.print("Enter new email: ");
                            String newEmail = readEmail(sc);
                            try {
                                manager.updateEmail(updateId, newEmail);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 6:
                            System.out.print("Enter new phone number: ");
                            String newPhoneNumber = readPhoneNumber(sc);
                            try {
                                manager.updatePhoneNumber(updateId, newPhoneNumber);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 7:
                            System.out.print("Enter new marks: ");
                            double newMarks = readDouble(sc);
                            try {
                                manager.updateMarks(updateId, newMarks);
                            } catch (StudentNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        case 8:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid update choice!");
                            break;
                    }

                    break;
                case 4:

                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = readInt(sc);
                    try {
                        manager.deleteStudent(deleteId);
                    } catch (StudentNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = readInt(sc);

                    try {
                        manager.searchStudent(searchId);
                    } catch (StudentNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 6:

                    System.out.println("Exiting Student Management System...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
    }

    public static int readInt(Scanner sc) {

        while (true) {

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                System.out.print("Try again: ");
            }
        }
    }

    public static double readDouble(Scanner sc) {

        while (true) {

            String input = sc.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                System.out.print("Try again: ");
            }
        }
    }

    public static LocalDate readDate(Scanner sc) {

        while (true) {

            String input = sc.nextLine();

            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid DOB! Use yyyy-MM-dd format.");
                System.out.print("Try again: ");
            }
        }
    }

    public static String readText(Scanner sc) {

        while (true) {

            String name = sc.nextLine();

            if (name.matches("[a-zA-Z ]+")) {
                return name;
            }

            System.out.println("Invalid input! Only letters are allowed.");
            System.out.print("Try again: ");
        }
    }

    public static String readPhoneNumber(Scanner sc) {

        while (true) {

            String phone = sc.nextLine();

            if (phone.matches("[6-9][0-9]{9}")) {
                return phone;
            }

            System.out.println("Invalid phone number! Enter 10 digits starting with 6-9.");
            System.out.print("Try again: ");
        }
    }

    public static String readEmail(Scanner sc) {

        while (true) {

            String email = sc.nextLine();

            if (email.matches("[a-z][a-z0-9]*@[a-z]+\\.[a-z]{2,}")) {
                return email;
            }

            System.out.println("Invalid email format!");
            System.out.print("Try again: ");
        }
    }
}