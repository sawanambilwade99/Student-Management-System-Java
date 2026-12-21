package com.labmentix.studentmanagement;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Handles student CRUD operations and CSV file storage.
 */
public class StudentManager {
    private final Map<Integer, Student> students = new LinkedHashMap<>();
    private final Path dataFile;

    public StudentManager() {
        this(Paths.get("data", "students.csv"));
    }

    StudentManager(Path dataFile) {
        this.dataFile = dataFile;
        load();
    }

    public boolean add(Student student) {
        if (students.containsKey(student.getId())) return false;
        students.put(student.getId(), student);
        save();
        return true;
    }

    public Student find(int id) {
        return students.get(id);
    }

    public Collection<Student> getAll() {
        return Collections.unmodifiableCollection(students.values());
    }

    public boolean update(int id, String name, String course, String email, double marks) {
        Student student = students.get(id);
        if (student == null) return false;
        student.setName(name);
        student.setCourse(course);
        student.setEmail(email);
        student.setMarks(marks);
        save();
        return true;
    }

    public boolean delete(int id) {
        if (students.remove(id) == null) return false;
        save();
        return true;
    }

    public List<Student> search(String keyword) {
        String query = keyword.toLowerCase(Locale.ROOT);
        List<Student> matches = new ArrayList<>();
        for (Student student : students.values()) {
            if (String.valueOf(student.getId()).contains(query)
                    || student.getName().toLowerCase(Locale.ROOT).contains(query)
                    || student.getCourse().toLowerCase(Locale.ROOT).contains(query)) {
                matches.add(student);
            }
        }
        return matches;
    }

    private void load() {
        if (!Files.exists(dataFile)) return;
        try {
            List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.trim().isEmpty() || line.startsWith("id,")) continue;
                String[] p = line.split(",", -1);
                if (p.length != 5) continue;
                try {
                    Student student = new Student(
                            Integer.parseInt(p[0]), unescape(p[1]), unescape(p[2]),
                            unescape(p[3]), Double.parseDouble(p[4]));
                    students.put(student.getId(), student);
                } catch (NumberFormatException ignored) {
                    // Ignore malformed rows rather than preventing the app from starting.
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not read saved data: " + e.getMessage());
        }
    }

    private String unescape(String value) {
        return value.replace("\"\"", "\"");
    }

    private void save() {
        try {
            Path parent = dataFile.getParent();
            if (parent != null) Files.createDirectories(parent);
            try (BufferedWriter writer = Files.newBufferedWriter(dataFile, StandardCharsets.UTF_8)) {
                writer.write("id,name,course,email,marks");
                writer.newLine();
                for (Student student : students.values()) {
                    writer.write(student.toCsv());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save data: " + e.getMessage());
        }
    }
}
