# Student Management System (Core Java)

A beginner-friendly console application built with Core Java. It supports basic student record management and saves records locally in a CSV file.

## Features
- Add a student
- View all student records
- Search by student ID, name, or course
- Update a student record
- Delete a student record
- Validate required fields and marks (0–100)
- Automatically save records in `data/students.csv`

## Requirements
- JDK 8 or later
- Command Prompt / Terminal, or an IDE such as IntelliJ IDEA, Eclipse, or VS Code

## Run using Command Prompt / Terminal

Open a terminal in the project folder and run:

```bash
javac -d out src/com/labmentix/studentmanagement/*.java
java -cp out com.labmentix.studentmanagement.Main
```

The program creates the `data` folder and `students.csv` file after the first successful add/update/delete operation.

## Run in VS Code
1. Install a JDK (8 or later).
2. Install the **Extension Pack for Java**.
3. Open this project folder in VS Code.
4. Open `src/com/labmentix/studentmanagement/Main.java`.
5. Click **Run** above the `main` method.

## Project structure

```text
Student_Management_System_Java/
├── src/
│   └── com/labmentix/studentmanagement/
│       ├── Main.java
│       ├── Student.java
│       └── StudentManager.java
└── README.md
```

## Concepts used
- Classes and objects
- Encapsulation
- Methods and constructors
- Collections (`Map`, `List`, `ArrayList`)
- File handling
- Exception handling
- Input validation

## Important before submission
This is a starter academic project. Run it on your computer, test every menu option, add your own sample records, and make sure you can explain the code. Personalize the project and follow the internship provider's exact submission instructions. Do not claim features or technologies that are not included.
