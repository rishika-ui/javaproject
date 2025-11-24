package com.unimanager.controller;

import com.unimanager.service.UniversityService;
import com.unimanager.util.LoggerUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class UniversityController {
    private static final Logger logger = LoggerUtil.getLogger(UniversityController.class);
    
    private final UniversityService universityService;
    private final StudentController studentController;
    private final CourseController courseController;

    public UniversityController(UniversityService universityService) {
        this.universityService = universityService;
        this.studentController = new StudentController(universityService);
        this.courseController = new CourseController(universityService);
    }

    public Map<String, Object> getUniversityDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        
        // Basic statistics
        dashboard.put("totalStudents", studentController.getStudentCount());
        dashboard.put("totalCourses", courseController.getCourseCount());
        dashboard.put("availableCourses", courseController.getAvailableCoursesCount());
        
        // Performance metrics
        var systemStats = universityService.getSystemStatistics();
        dashboard.put("averageGPA", systemStats.get("averageGPA"));
        dashboard.put("departmentStats", systemStats.get("departmentStats"));
        
        // Recent activities (simulated)
        dashboard.put("recentEnrollments", getRecentEnrollments());
        dashboard.put("systemStatus", "OPERATIONAL");
        dashboard.put("gradingStrategy", universityService.getCurrentGradingStrategy());
        
        logger.info("📊 Dashboard data generated successfully");
        return dashboard;
    }

    public void enrollStudentInCourse(String studentId, String courseCode) {
        try {
            universityService.enrollStudent(studentId, courseCode);
            logger.info("✅ Enrollment successful via controller: " + studentId + " → " + courseCode);
        } catch (Exception e) {
            logger.warning("❌ Enrollment failed: " + e.getMessage());
            throw new RuntimeException("Enrollment failed: " + e.getMessage(), e);
        }
    }

    public void assignGradeToStudent(String studentId, String courseCode, double score, double maxScore) {
        universityService.assignGrade(studentId, courseCode, score, maxScore);
        logger.info("📊 Grade assigned via controller: " + studentId + " - " + courseCode);
    }

    public Map<String, Object> getStudentPerformanceReport(String studentId) {
        var student = studentController.getStudentById(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }

        Map<String, Object> report = new HashMap<>();
        report.put("student", student);
        report.put("performanceLevel", getPerformanceLevel(student.getGpa()));
        report.put("recommendations", generateRecommendations(student));
        
        return report;
    }

   
