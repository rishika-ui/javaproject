package com.unimanager.repository;

import com.unimanager.entity.Course;
import com.unimanager.entity.Professor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseRepository extends Repository<Course, String> {
    private static CourseRepository instance;

    private CourseRepository() {}

    public static synchronized CourseRepository getInstance() {
        if (instance == null) {
            instance = new CourseRepository();
        }
        return instance;
    }

    public void addCourse(Course course) {
        add(course.getCourseCode(), course);
    }

    public Optional<Course> findCourseByCode(String courseCode) {
        return findById(courseCode);
    }

    public List<Course> getAllCourses() {
        return findAll();
    }

    public List<Course> findCoursesByInstructor(Professor professor) {
        return findAll().stream()
                .filter(course -> course.getInstructor() != null && 
                                 course.getInstructor().equals(professor))
                .toList();
    }

    public List<Course> findCoursesWithAvailableSeats() {
        return findAll().stream()
                .filter(course -> !course.isFull())
                .toList();
    }

    public List<Course> findCoursesByName(String name) {
        return findAll().stream()
                .filter(course -> course.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public boolean removeCourse(String courseCode) {
        return remove(courseCode);
    }
}