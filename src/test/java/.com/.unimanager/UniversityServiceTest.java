package com.unimanager;

import com.unimanager.entity.Student;
import com.unimanager.enums.Department;
import com.unimanager.exception.UniversityException;
import com.unimanager.service.UniversityService;
import org.junit.jupiter.api.*;

import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UniversityServiceTest {
    private static UniversityService universityService;

    @BeforeAll
    static void setUp() {
        universityService = UniversityService.getInstance();
        universityService.initializeSystem();
    }

    @Test
    @Order(1)
    void testSystemInitialization() {
        assertNotNull(universityService);
        assertTrue(universityService.isRunning());
        
        // Check if sample data was loaded
        assertTrue(universityService.getStudentRepository().count() > 0);
        assertTrue(universityService.getCourseRepository().count() > 0);
    }

    @Test
    @Order(2)
    void testStudentEnrollment_Success() {
        assertDoesNotThrow(() -> {
            universityService.enrollStudent("S001", "CS201");
        });
    }

    @Test
    @Order(3)
    void testStudentEnrollment_Duplicate() {
        UniversityException exception = assertThrows(UniversityException.class, () -> {
            universityService.enrollStudent("S001", "CS201"); // Already enrolled
        });
        assertTrue(exception.getMessage().contains("DUPLICATE_ENROLLMENT"));
    }

    @Test
    @Order(4)
    void testAsyncEnrollment() throws ExecutionException, InterruptedException {
        var future = universityService.enrollStudentAsync("S002", "MATH201");
        assertDoesNotThrow(() -> future.get());
    }

    @Test
    @Order(5)
    void testTopPerformingStudents() {
        var topStudents = universityService.getTopPerformingStudents(2);
        assertNotNull(topStudents);
        assertTrue(topStudents.size() <= 2);
        
        // Verify GPA order (descending)
        if (topStudents.size() > 1) {
            assertTrue(topStudents.get(0).getGpa() >= topStudents.get(1).getGpa());
        }
    }

    @Test
    @Order(6)
    void testDepartmentStatistics() {
        var deptStats = universityService.getDepartmentAverageGPAs();
        assertNotNull(deptStats);
        
        // Should have statistics for departments with students
        assertTrue(deptStats.size() > 0);
    }

    @Test
    @Order(7)
    void testSystemStatistics() {
        var stats = universityService.getSystemStatistics();
        assertNotNull(stats);
        assertTrue(stats.containsKey("totalStudents"));
        assertTrue(stats.containsKey("totalCourses"));
        assertTrue(stats.containsKey("averageGPA"));
    }

    @Test
    @Order(8)
    void testGradeAssignment() {
        assertDoesNotThrow(() -> {
            universityService.assignGrade("S001", "CS201", 85.5, 100.0);
        });
        
        // Verify the student's GPA was updated
        var student = universityService.getStudentRepository().findStudentById("S001");
        assertTrue(student.isPresent());
        assertTrue(student.get().getGpa() > 0);
    }

    @AfterAll
    static void tearDown() {
        if (universityService != null) {
            universityService.shutdown();
        }
    }
}
