package com.unimanager.controller;

import com.unimanager.dto.StudentDTO;
import com.unimanager.entity.Student;
import com.unimanager.enums.Department;
import com.unimanager.service.UniversityService;

import java.util.List;
import java.util.stream.Collectors;

public class StudentController {
    private final UniversityService universityService;

    public StudentController(UniversityService universityService) {
        this.universityService = universityService;
    }

    public List<StudentDTO> getAllStudents() {
        return universityService.getStudentRepository().getAllStudents().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public StudentDTO getStudentById(String studentId) {
        return universityService.getStudentRepository()
                .findStudentById(studentId)
                .map(this::convertToDTO)
                .orElse(null);
    }

    public List<StudentDTO> getStudentsByDepartment(Department department) {
        return universityService.getStudentRepository()
                .findStudentsByDepartment(department).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<StudentDTO> getTopPerformingStudents(int count) {
        return universityService.getTopPerformingStudents(count).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private StudentDTO convertToDTO(Student student) {
        var grades = student.getGrades().entrySet().stream()
                .collect(Collectors.toMap(
                    entry -> entry.getKey().getCourseCode(),
                    entry -> entry.getValue().getLetter()
                ));

        return new StudentDTO(
                student.getId(),
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getDepartment(),
                student.getEnrollmentYear(),
                student.getGpa(),
                student.getTotalCredits(),
                grades
        );
    }

    public long getStudentCount() {
        return universityService.getStudentRepository().count();
    }

    public long getStudentCountByDepartment(Department department) {
        return universityService.getStudentRepository()
                .findStudentsByDepartment(department).size();
    }
}