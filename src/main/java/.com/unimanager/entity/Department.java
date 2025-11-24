package com.unimanager.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private String code;
    private String name;
    private String headOfDepartment;
    private List<Course> courses;
    private List<Professor> professors;

    public Department(String code, String name) {
        this.code = code;
        this.name = name;
        this.courses = new ArrayList<>();
        this.professors = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addProfessor(Professor professor) {
        professors.add(professor);
        professor.setDepartment(this);
    }

    // Getters and setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getHeadOfDepartment() { return headOfDepartment; }
    public void setHeadOfDepartment(String headOfDepartment) { this.headOfDepartment = headOfDepartment; }
    public List<Course> getCourses() { return Collections.unmodifiableList(courses); }
    public List<Professor> getProfessors() { return Collections.unmodifiableList(professors); }

    @Override
    public String toString() {
        return String.format("Department{code='%s', name='%s', courses=%d, professors=%d}",
                code, name, courses.size(), professors.size());
    }
}