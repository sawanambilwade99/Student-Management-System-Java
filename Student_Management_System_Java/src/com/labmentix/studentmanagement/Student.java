package com.labmentix.studentmanagement;

/**
 * Represents one student record.
 */
public class Student {
    private final int id;
    private String name;
    private String course;
    private String email;
    private double marks;

    public Student(int id, String name, String course, String email, double marks) {
        this.id = id;
        this.name = name;
        this.course = nameOrEmpty(course);
        this.email = nameOrEmpty(email);
        this.marks = marks;
    }

    private static String nameOrEmpty(String value) {
        return value == null ? "" : value.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }
    public double getMarks() { return marks; }

    public void setName(String name) { this.name = nameOrEmpty(name); }
    public void setCourse(String course) { this.course = nameOrEmpty(course); }
    public void setEmail(String email) { this.email = nameOrEmpty(email); }
    public void setMarks(double marks) { this.marks = marks; }

    public String toCsv() {
        return id + "," + escape(name) + "," + escape(course) + "," + escape(email) + "," + marks;
    }

    private static String escape(String value) {
        return value.replace("\"", "\"\"");
    }

    @Override
    public String toString() {
        return String.format("%-6d %-22s %-18s %-28s %6.2f", id, name, course, email, marks);
    }
}
