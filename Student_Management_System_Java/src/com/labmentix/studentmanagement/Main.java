package com.labmentix.studentmanagement;

import java.util.*;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final StudentManager MANAGER = new StudentManager();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Student Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--------------- MENU ----------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        int id = readInt("Student ID: ");
        if (MANAGER.find(id) != null) {
            System.out.println("This ID already exists.");
            return;
        }
        Student student = readStudentDetails(id);
        System.out.println(MANAGER.add(student) ? "Student added successfully." : "Could not add student.");
    }

    private static void viewStudents() {
        System.out.println("\n--- Student Records ---");
        if (MANAGER.getAll().isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printHeader();
        for (Student student : MANAGER.getAll()) System.out.println(student);
    }

    private static void searchStudent() {
        System.out.print("Enter student ID, name, or course: ");
        String keyword = SCANNER.nextLine().trim();
        List<Student> matches = MANAGER.search(keyword);
        if (matches.isEmpty()) {
            System.out.println("No matching student found.");
            return;
        }
        printHeader();
        for (Student student : matches) System.out.println(student);
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        Student existing = MANAGER.find(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Enter the new details:");
        Student updated = readStudentDetails(id);
        MANAGER.update(id, updated.getName(), updated.getCourse(), updated.getEmail(), updated.getMarks());
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        System.out.println(MANAGER.delete(id)
                ? "Student deleted successfully."
                : "Student not found.");
    }

    private static Student readStudentDetails(int id) {
        String name = readNonEmpty("Name: ");
        String course = readNonEmpty("Course: ");
        String email = readNonEmpty("Email: ");
        double marks = readMarks("Marks (0-100): ");
        return new Student(id, name, course, email, marks);
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double marks = Double.parseDouble(SCANNER.nextLine().trim());
                if (marks >= 0 && marks <= 100) return marks;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number between 0 and 100.");
        }
    }

    private static void printHeader() {
        System.out.printf("%-6s %-22s %-18s %-28s %6s%n",
                "ID", "NAME", "COURSE", "EMAIL", "MARKS");
        System.out.println("----------------------------------------------------------------------------------------");
    }
}
