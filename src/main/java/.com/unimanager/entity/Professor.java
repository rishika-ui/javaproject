package com.unimanager.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Professor extends Person {
    private String employeeId;
    private Department department;
    private String specialization;
    private double salary;
    private List<Course> teachingCourses;

    public Professor(String id, String firstName, String lastName, String employeeId) {
        super(id, firstName, lastName);
        this.employeeId = employeeId;
        this.teachingCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Professor";
    }

    public void assignCourse(Course course) {
        if (!teachingCourses.contains(course)) {
            teachingCourses.add(course);
            course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        teachingCourses.remove(course);
        if (course.getInstructor() == this) {
            course.setInstructor(null);
        }
    }

    // Getters and setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    
    public List<Course> getTeachingCourses() { return Collections.unmodifiableList(teachingCourses); }

    @Override
    public String toString() {
        return String.format("Professor{id='%s', name='%s', department=%s, courses=%d}",
                getId(), getFullName(), department != null ? department.getName() : "None", 
                teachingCourses.size());
    }
}