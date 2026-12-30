# Student Management System

A console-based Student Management System developed using Java. This application allows users to manage student records through CRUD operations with input validation, exception handling, and file-based data persistence.

## Features

- Add new student records
- View all students
- Update student details
- Delete student records
- Search students by ID
- Validate student information
- Prevent duplicate student IDs, emails, and phone numbers
- Handle invalid inputs and file records
- Store student records permanently using file handling
- Automatically load saved records when the application starts

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Exception Handling
- Java File Handling
- LocalDate
- Regular Expressions

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── model/
│   │   └── Student.java
│   ├── service/
│   │   └── StudentManager.java
│   ├── utils/
│   │   └── FileManager.java
│   └── exceptions/
│       └── StudentNotFoundException.java
│
├── data/
│   └── students.txt
│
├── README.md
└── .gitignore
```

## How It Works

- **Main.java:** Handles the application menu and user input.
- **Student.java:** Defines student details and validates student information.
- **StudentManager.java:** Manages student CRUD operations and business logic.
- **FileManager.java:** Handles saving and loading student records.
- **StudentNotFoundException.java:** Handles cases where a requested student ID does not exist.
- **students.txt:** Stores student records permanently.

## How to Run

### 1. Clone the Repository

```bash
git clone <repository-url>
```

### 2. Navigate to the Project Directory

```bash
cd StudentManagementSystem
```

### 3. Compile the Java Files

```bash
javac -d out src/Main.java src/model/Student.java src/service/StudentManager.java src/utils/FileManager.java src/exceptions/StudentNotFoundException.java
```

### 4. Run the Application

```bash
java -cp out Main
```

## Data Storage

Student records are stored in `data/students.txt` using file handling.

The application automatically loads existing student records when it starts and saves changes to the file.

## Validation

The application validates:

- Student ID
- Student name
- Age
- Date of birth
- Department
- Email address
- Phone number
- Marks

Duplicate student IDs, email addresses, and phone numbers are not allowed.
