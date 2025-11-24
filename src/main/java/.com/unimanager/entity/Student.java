package com.unimanager.entity;

import com.unimanager.enums.Grade;

import java.util.*;
import java.util.stream.Collectors;

public class Student extends Person {
    private String studentId;
    private Department department;
    private int enrollmentYear;
    private double gpa;
    private List<Course> enrolledCourses;
    private Map<Course, Grade> grades;

    public Student(String id, String firstName, String lastName, String studentId) {
        super(id, firstName, lastName);
        this.studentId = studentId;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
        this.enrollmentYear = java.time.Year.now().getValue();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
        }
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        grades.remove(course);
        course.removeStudent(this);
        calculateGPA();
    }

    public void assignGrade(Course course, Grade grade) {
        if (enrolledCourses.contains(course)) {
            grades.put(course, grade);
            calculateGPA();
        } else {
            throw new IllegalArgumentException("Student is not enrolled in this course");
        }
    }

    private void calculateGPA() {
        if (grades.isEmpty()) {
            gpa = 0.0;
            return;
        }

        double totalPoints = grades.values().stream()
                .mapToDouble(Grade::getGradePoints)
                .sum();
        gpa = totalPoints / grades.size();
    }

    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    public List<Course> getCompletedCourses() {
        return grades.keySet().stream()
                .collect(Collectors.toList());
    }

    // Getters and setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }
    
    public double getGpa() { return gpa; }
    
    public List<Course> getEnrolledCourses() { return Collections.unmodifiableList(enrolledCourses); }
    
    public Map<Course, Grade> getGrades() { return Collections.unmodifiableMap(grades); }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', gpa=%.2f, courses=%d}",
                getId(), getFullName(), gpa, enrolledCourses.size());
    }
}