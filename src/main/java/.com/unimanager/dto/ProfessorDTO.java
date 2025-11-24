package com.unimanager.dto;

import com.unimanager.enums.Department;

import java.util.List;

public class ProfessorDTO {
    private String id;
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private Department department;
    private String specialization;
    private double salary;
    private List<String> teachingCourses; // Course codes
    private int coursesCount;

    // Constructors
    public ProfessorDTO() {}

    public ProfessorDTO(String id, String employeeId, String firstName, String lastName, 
                       String email, Department department, String specialization, 
                       double salary, List<String> teachingCourses, int coursesCount) {
        this.id = id;
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.specialization = specialization;
        this.salary = salary;
        this.teachingCourses = teachingCourses;
        this.coursesCount = coursesCount;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public List<String> getTeachingCourses() { return teachingCourses; }
    public void setTeachingCourses(List<String> teachingCourses) { this.teachingCourses = teachingCourses; }

    public int getCoursesCount() { return coursesCount; }
    public void setCoursesCount(int coursesCount) { this.coursesCount = coursesCount; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return String.format("ProfessorDTO{id='%s', name='%s %s', department=%s, courses=%d}",
                id, firstName, lastName, department, coursesCount);
    }
}
