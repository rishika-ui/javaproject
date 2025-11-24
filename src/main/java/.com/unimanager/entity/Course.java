package com.unimanager.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Course {
    private final String courseCode;
    private String name;
    private Professor instructor;
    private int maxCapacity;
    private List<Student> enrolledStudents;
    private int credits;

    public Course(String courseCode, String name, Professor instructor, int maxCapacity) {
        this.courseCode = Objects.requireNonNull(courseCode, "Course code cannot be null");
        this.name = Objects.requireNonNull(name, "Course name cannot be null");
        this.instructor = instructor;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new ArrayList<>();
        this.credits = 3; // Default credits
    }

    public void addStudent(Student student) {
        if (enrolledStudents.size() < maxCapacity) {
            enrolledStudents.add(student);
        } else {
            throw new IllegalStateException("Course is at maximum capacity");
        }
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    public boolean isFull() {
        return enrolledStudents.size() >= maxCapacity;
    }

    public int getAvailableSeats() {
        return maxCapacity - enrolledStudents.size();
    }

    // Getters and setters
    public String getCourseCode() { return courseCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Professor getInstructor() { return instructor; }
    public void setInstructor(Professor instructor) { this.instructor = instructor; }
    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public List<Student> getEnrolledStudents() { return Collections.unmodifiableList(enrolledStudents); }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseCode, course.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
    }

    @Override
    public String toString() {
        return String.format("Course{code='%s', name='%s', instructor=%s, enrolled=%d/%d}",
                courseCode, name, instructor != null ? instructor.getFullName() : "None",
                enrolledStudents.size(), maxCapacity);
    }
}