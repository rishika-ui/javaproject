package com.unimanager.dto;

import com.unimanager.enums.Department;

import java.util.Map;

public class StudentDTO {
    private String id;
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private Department department;
    private int enrollmentYear;
    private double gpa;
    private int totalCredits;
    private Map<String, String> grades; // Course code -> Grade

    // Constructors
    public StudentDTO() {}

    public StudentDTO(String id, String studentId, String firstName, String lastName, 
                     String email, Department department, int enrollmentYear, 
                     double gpa, int totalCredits, Map<String, String> grades) {
        this.id = id;
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.enrollmentYear = enrollmentYear;
        this.gpa = gpa;
        this.totalCredits = totalCredits;
        this.grades = grades;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public int getTotalCredits() { return totalCredits; }
    public void setTotalCredits(int totalCredits) { this.totalCredits = totalCredits; }

    public Map<String, String> getGrades() { return grades; }
    public void setGrades(Map<String, String> grades) { this.grades = grades; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return String.format("StudentDTO{id='%s', name='%s %s', department=%s, gpa=%.2f}",
                id, firstName, lastName, department, gpa);
    }
}
