package com.unimanager.repository;

import com.unimanager.entity.Student;
import com.unimanager.enums.Department;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentRepository extends Repository<Student, String> {
    private static StudentRepository instance;

    private StudentRepository() {}

    public static synchronized StudentRepository getInstance() {
        if (instance == null) {
            instance = new StudentRepository();
        }
        return instance;
    }

    public void addStudent(Student student) {
        add(student.getId(), student);
    }

    public Optional<Student> findStudentById(String id) {
        return findById(id);
    }

    public Optional<Student> findStudentByStudentId(String studentId) {
        return findAll().stream()
                .filter(student -> student.getStudentId().equals(studentId))
                .findFirst();
    }

    public List<Student> getAllStudents() {
        return findAll();
    }

    public List<Student> findStudentsByDepartment(Department department) {
        return findAll().stream()
                .filter(student -> student.getDepartment() == department)
                .toList();
    }

    public List<Student> findStudentsByEnrollmentYear(int year) {
        return findAll().stream()
                .filter(student -> student.getEnrollmentYear() == year)
                .toList();
    }

    public List<Student> findTopPerformingStudents(int limit) {
        return findAll().stream()
                .sorted((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()))
                .limit(limit)
                .toList();
    }

    public List<Student> findStudentsWithGPAAbove(double minGPA) {
        return findAll().stream()
                .filter(student -> student.getGpa() >= minGPA)
                .toList();
    }

    public boolean removeStudent(String id) {
        return remove(id);
    }

    public long countStudentsByDepartment(Department department) {
        return findAll().stream()
                .filter(student -> student.getDepartment() == department)
                .count();
    }
}