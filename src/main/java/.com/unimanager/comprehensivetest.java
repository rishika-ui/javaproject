package com.unimanager;

import com.unimanager.controller.UniversityController;
import com.unimanager.decorator.HonorsCourseDecorator;
import com.unimanager.decorator.OnlineCourseDecorator;
import com.unimanager.dto.StudentDTO;
import com.unimanager.entity.Course;
import com.unimanager.service.UniversityService;
import com.unimanager.util.ValidationUtil;
import org.junit.jupiter.api.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ComprehensiveTest {
    private static UniversityService universityService;
    private static UniversityController universityController;

    @BeforeAll
    static void setUp() {
        universityService = UniversityService.getInstance();
        universityService.initializeSystem();
        universityController = new UniversityController(universityService);
    }

    @Test
    @Order(1)
    void testDecoratorPattern() {
        var course = universityService.getCourseRepository().findCourseByCode("CS101");
        assertTrue(course.isPresent());
        
        var honorsCourse = new HonorsCourseDecorator(course.get());
        var onlineCourse = new OnlineCourseDecorator(course.get(), "Zoom", "test-link");
        
        assertTrue(honorsCourse.getName().contains("Honors"));
        assertTrue(onlineCourse.getName().contains("Online"));
        assertTrue(onlineCourse.getMaxCapacity() > course.get().getMaxCapacity());
    }

    @Test
    @Order(2)
    void testDTOPattern() {
        var studentController = new com.unimanager.controller.StudentController(universityService);
        var students = studentController.getAllStudents();
        
        assertFalse(students.isEmpty());
        assertTrue(students.get(0) instanceof StudentDTO);
        assertNotNull(students.get(0).getFullName());
    }

    @Test
    @Order(3)
    void testControllerLayer() {
        var dashboard = universityController.getUniversityDashboard();
        
        assertNotNull(dashboard);
        assertTrue(dashboard.containsKey("totalStudents"));
        assertTrue(dashboard.containsKey("totalCourses"));
        assertTrue((Integer) dashboard.get("totalStudents") > 0);
    }

    @Test
    @Order(4)
    void testValidation() {
        // Test valid cases
        assertTrue(ValidationUtil.isValidEmail("test@example.com"));
        assertTrue(ValidationUtil.isValidName("John Doe"));
        assertTrue(ValidationUtil.isValidGPA(3.5));
        
        // Test invalid cases
        assertFalse(ValidationUtil.isValidEmail("invalid-email"));
        assertFalse(ValidationUtil.isValidName("123Invalid"));
        assertFalse(ValidationUtil.isValidGPA(4.5));
    }

    @Test
    @Order(5)
    void testJsonUtil() {
        Map<String, Object> testData = Map.of(
            "name", "Test Student",
            "gpa", 3.8,
            "isActive", true
        );
        
        String json = com.unimanager.util.JsonUtil.toJson(testData);
        assertNotNull(json);
        assertTrue(json.contains("Test Student"));
        assertTrue(json.contains("3.8"));
    }

    @AfterAll
    static void tearDown() {
        if (universityService != null) {
            universityService.shutdown();
        }
    }
}