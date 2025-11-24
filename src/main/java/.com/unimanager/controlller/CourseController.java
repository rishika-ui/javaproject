package com.unimanager.controller;

import com.unimanager.dto.CourseDTO;
import com.unimanager.entity.Course;
import com.unimanager.service.UniversityService;

import java.util.List;
import java.util.stream.Collectors;

public class CourseController {
    private final UniversityService universityService;

    public CourseController(UniversityService universityService) {
        this.universityService = universityService;
    }

    public List<CourseDTO> getAllCourses() {
        return universityService.getCourseRepository().getAllCourses().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CourseDTO getCourseByCode(String courseCode) {
        return universityService.getCourseRepository()
                .findCourseByCode(courseCode)
                .map(this::convertToDTO)
                .orElse(null);
    }

    public List<CourseDTO> getCoursesWithAvailableSeats() {
        return universityService.getCourseRepository()
                .findCoursesWithAvailableSeats().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CourseDTO> searchCoursesByName(String name) {
        return universityService.getCourseRepository()
                .findCoursesByName(name).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CourseDTO convertToDTO(Course course) {
        String instructorName = course.getInstructor() != null ? 
                course.getInstructor().getFullName() : "Not Assigned";
        String instructorId = course.getInstructor() != null ? 
                course.getInstructor().getId() : null;

        return new CourseDTO(
                course.getCourseCode(),
                course.getName(),
                instructorName,
                instructorId,
                course.getMaxCapacity(),
                course.getEnrolledStudents().size(),
                course.getCredits(),
                !course.isFull(),
                course.getAvailableSeats()
        );
    }

    public long getCourseCount() {
        return universityService.getCourseRepository().count();
    }

    public long getAvailableCoursesCount() {
        return universityService.getCourseRepository()
                .findCoursesWithAvailableSeats().size();
    }
}
