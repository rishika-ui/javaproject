package com.unimanager;

import com.unimanager.service.UniversityService;
import com.unimanager.strategy.LenientGradingStrategy;
import com.unimanager.strategy.StrictGradingStrategy;
import com.unimanager.util.LoggerUtil;

import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = LoggerUtil.getLogger(Main.class);
    private static final Scanner scanner = new Scanner(System.in);
    private static UniversityService universityService;

    public static void main(String[] args) {
        try {
            logger.info("🚀 Starting UniManager Pro - Advanced University Management System");
            logger.info("📋 Java Version: " + System.getProperty("java.version"));
            logger.info("🏠 User: " + System.getProperty("user.name"));
            
            // Demonstrate modern Java features
            demonstrateJavaFeatures();
            
            // Initialize the university service
            universityService = UniversityService.getInstance();
            universityService.initializeSystem();
            
            // Run async initialization tasks
            runAsyncOperations();
            
            // Start interactive demo
            runInteractiveDemo();
            
        } catch (Exception e) {
            logger.severe("❌ Application failed to start: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        } finally {
            shutdown();
        }
    }
    
    private static void demonstrateJavaFeatures() {
        logger.info("--- Modern Java Features Demonstration ---");
        
        // Java 10+ Local variable type inference
        var features = java.util.List.of("Records", "Pattern Matching", "Text Blocks", "Switch Expressions");
        
        // Enhanced switch expressions (Java 14+)
        features.forEach(feature -> {
            String description = switch (feature) {
                case "Records" -> "Immutable data carriers";
                case "Pattern Matching" -> "Simplified instanceof checks";
                case "Text Blocks" -> "Multi-line string literals";
                case "Switch Expressions" -> "Expression-oriented switch";
                default -> "Unknown feature";
            };
            logger.info("🔹 " + feature + ": " + description);
        });
        
        // Text blocks (Java 15+)
        String systemInfo = """
            {
                "system": "UniManager Pro",
                "version": "2.0.0",
                "javaVersion": "%s",
                "features": %s
            }
            """.formatted(System.getProperty("java.version"), features);
        
        logger.info("📄 System Info:\n" + systemInfo);
        logger.info("----------------------------------------");
    }
    
    private static void runAsyncOperations() {
        logger.info("🔄 Starting asynchronous operations...");
        
        CompletableFuture<Void> future1 = CompletableFuture.runAsync(() -> {
            logger.info("📊 Processing student analytics...");
            try { 
                Thread.sleep(1500); 
                universityService.performComprehensiveAnalysis();
            } catch (InterruptedException e) { 
                Thread.currentThread().interrupt(); 
            }
        });
        
        CompletableFuture<Void> future2 = CompletableFuture.runAsync(() -> {
            logger.info("🔍 Running system diagnostics...");
            try { 
                Thread.sleep(1000); 
                var stats = universityService.getSystemStatistics();
                logger.info("📈 System Stats - Students: " + stats.get("totalStudents") + 
                           ", Courses: " + stats.get("totalCourses") +
                           ", Avg GPA: " + String.format("%.2f", stats.get("averageGPA")));
            } catch (InterruptedException e) { 
                Thread.currentThread().interrupt(); 
            }
        });
        
        CompletableFuture<Void> future3 = CompletableFuture.runAsync(() -> {
            logger.info("💾 Initializing data caches...");
            try { 
                Thread.sleep(800); 
                logger.info("✅ Data caches initialized successfully");
            } catch (InterruptedException e) { 
                Thread.currentThread().interrupt(); 
            }
        });
        
        CompletableFuture.allOf(future1, future2, future3)
            .thenRun(() -> logger.info("🎉 All background operations completed successfully"))
            .join();
    }
    
    private static void runInteractiveDemo() {
        logger.info("\n🎮 Starting Interactive Demo");
        logger.info("==============================");
        
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1" -> displaySystemStats();
                case "2" -> demonstrateGradingStrategies();
                case "3" -> demonstrateStudentOperations();
                case "4" -> demonstrateAsyncOperations();
                case "5" -> running = false;
                default -> logger.warning("⚠️ Invalid choice. Please select 1-5.");
            }
        }
        
        logger.info("👋 Thank you for using UniManager Pro!");
    }
    
    private static void displayMenu() {
        System.out.println("\n=== UniManager Pro Demo ===");
        System.out.println("1. Display System Statistics");
        System.out.println("2. Demonstrate Grading Strategies");
        System.out.println("3. Demonstrate Student Operations");
        System.out.println("4. Demonstrate Async Operations");
        System.out.println("5. Exit");
        System.out.print("Choose an option (1-5): ");
    }
    
    private static void displaySystemStats() {
        var stats = universityService.getSystemStatistics();
        logger.info("\n📊 SYSTEM STATISTICS:");
        logger.info("====================");
        logger.info("Total Students: " + stats.get("totalStudents"));
        logger.info("Total Courses: " + stats.get("totalCourses"));
        logger.info("Average GPA: " + String.format("%.2f", stats.get("averageGPA")));
        logger.info("Courses with Available Seats: " + stats.get("coursesWithAvailableSeats"));
        
        var deptStats = universityService.getDepartmentAverageGPAs();
        logger.info("\n📈 DEPARTMENT GPAs:");
        deptStats.forEach((dept, gpa) -> 
            logger.info("  " + dept.getFullName() + ": " + String.format("%.2f", gpa))
        );
    }
    
    private static void demonstrateGradingStrategies() {
        logger.info("\n🎯 GRADING STRATEGIES DEMONSTRATION");
        logger.info("==================================");
        
        double score = 85.0;
        double maxScore = 100.0;
        
        // Test different grading strategies
        logger.info("Testing score: " + score + "/" + maxScore);
        
        // Standard strategy
        var standardGrade = universityService.calculateGrade(score, maxScore);
        logger.info("📊 Standard Strategy: " + standardGrade.getLetter() + " (" + standardGrade.getDescription() + ")");
        
        // Lenient strategy
        universityService.setGradingStrategy(new LenientGradingStrategy());
        var lenientGrade = universityService.calculateGrade(score, maxScore);
        logger.info("😊 Lenient Strategy: " + lenientGrade.getLetter() + " (" + lenientGrade.getDescription() + ")");
        
        // Strict strategy
        universityService.setGradingStrategy(new StrictGradingStrategy());
        var strictGrade = universityService.calculateGrade(score, maxScore);
        logger.info("🎓 Strict Strategy: " + strictGrade.getLetter() + " (" + strictGrade.getDescription() + ")");
        
        // Restore standard strategy
        universityService.setGradingStrategy(new com.unimanager.strategy.StandardGradingStrategy());
    }
    
    private static void demonstrateStudentOperations() {
        logger.info("\n🎓 STUDENT OPERATIONS DEMONSTRATION");
        logger.info("==================================");
        
        try {
            // Display top students
            var topStudents = universityService.getTopPerformingStudents(3);
            logger.info("🏆 TOP 3 STUDENTS:");
            topStudents.forEach(student -> 
                logger.info("  " + student.getFullName() + " - GPA: " + 
                           String.format("%.2f", student.getGpa()) + 
                           " (" + student.getDepartment() + ")")
            );
            
            // Try to enroll a student in a new course
            logger.info("\n📝 Attempting new enrollment...");
            universityService.enrollStudent("S001", "CS201");
            logger.info("✅ Enrollment successful!");
            
        } catch (Exception e) {
            logger.warning("⚠️ Operation failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateAsyncOperations() {
        logger.info("\n⚡ ASYNC OPERATIONS DEMONSTRATION");
        logger.info("================================");
        
        logger.info("Starting 3 asynchronous enrollments...");
        
        CompletableFuture<Void> asyncOp1 = universityService.enrollStudentAsync("S002", "MATH201")
            .thenRun(() -> logger.info("✅ Async enrollment 1 completed"));
            
        CompletableFuture<Void> asyncOp2 = universityService.enrollStudentAsync("S003", "PHY101")
            .thenRun(() -> logger.info("✅ Async enrollment 2 completed"));
            
        CompletableFuture<Void> asyncOp3 = CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(1000);
                logger.info("✅ Async background task completed");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        CompletableFuture.allOf(asyncOp1, asyncOp2, asyncOp3)
            .thenRun(() -> logger.info("🎉 All async operations completed!"))
            .join();
    }
        private static void demonstrateDecoratorPattern() {
        logger.info("\n🎨 DECORATOR PATTERN DEMONSTRATION");
        logger.info("=================================");
        
        try {
            var course = universityService.getCourseRepository().findCourseByCode("CS101");
            if (course.isPresent()) {
                var originalCourse = course.get();
                
                // Create decorated courses
                var honorsCourse = new com.unimanager.decorator.HonorsCourseDecorator(originalCourse);
                var onlineCourse = new com.unimanager.decorator.OnlineCourseDecorator(
                    originalCourse, "Zoom", "https://zoom.us/j/123456"
                );
                
                logger.info("📚 Original Course: " + originalCourse.getName() + 
                           " (" + originalCourse.getCredits() + " credits)");
                logger.info("🏅 Honors Course: " + honorsCourse.getName() + 
                           " (" + honorsCourse.getCredits() + " credits)");
                logger.info("💻 Online Course: " + onlineCourse.getName() + 
                           " (Capacity: " + onlineCourse.getMaxCapacity() + ")");
                logger.info("🔗 Online Info: " + onlineCourse.getOnlineInfo());
                
            } else {
                logger.warning("Course CS101 not found for decorator demonstration");
            }
        } catch (Exception e) {
            logger.warning("Decorator demonstration failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateDTOPattern() {
        logger.info("\n📋 DTO PATTERN DEMONSTRATION");
        logger.info("============================");
        
        var studentController = new com.unimanager.controller.StudentController(universityService);
        var courseController = new com.unimanager.controller.CourseController(universityService);
        
        // Get students as DTOs
        var students = studentController.getAllStudents();
        logger.info("👥 STUDENT DTOs (" + students.size() + " students):");
        students.forEach(student -> 
            logger.info("  " + student.getFullName() + " - " + student.getDepartment() + 
                       " - GPA: " + String.format("%.2f", student.getGpa()))
        );
        
        // Get courses as DTOs
        var courses = courseController.getCoursesWithAvailableSeats();
        logger.info("\n📖 COURSE DTOs with available seats (" + courses.size() + " courses):");
        courses.forEach(course -> 
            logger.info("  " + course.getName() + " - " + course.getInstructorName() + 
                       " - Seats: " + course.getAvailableSeats() + "/" + course.getMaxCapacity())
        );
    }
    
    private static void demonstrateControllerLayer() {
        logger.info("\n🎛️ CONTROLLER LAYER DEMONSTRATION");
        logger.info("================================");
        
        var universityController = new com.unimanager.controller.UniversityController(universityService);
        
        // Get dashboard data
        var dashboard = universityController.getUniversityDashboard();
        logger.info("📊 UNIVERSITY DASHBOARD:");
        dashboard.forEach((key, value) -> 
            logger.info("  " + key + ": " + value)
        );
        
        // Demonstrate student performance report
        try {
            var performanceReport = universityController.getStudentPerformanceReport("S001");
            logger.info("\n📈 STUDENT PERFORMANCE REPORT:");
            performanceReport.forEach((key, value) -> 
                logger.info("  " + key + ": " + value)
            );
        } catch (Exception e) {
            logger.warning("Performance report failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateValidation() {
        logger.info("\n✅ VALIDATION DEMONSTRATION");
        logger.info("==========================");
        
        // Test validations
        logger.info("Testing email validation:");
        testValidation("alice@university.edu", () -> 
            com.unimanager.util.ValidationUtil.validateEmail("alice@university.edu"));
        testValidation("invalid-email", () -> 
            com.unimanager.util.ValidationUtil.validateEmail("invalid-email"));
        
        logger.info("Testing name validation:");
        testValidation("John Doe", () -> 
            com.unimanager.util.ValidationUtil.validateName("John Doe"));
        testValidation("J0hn", () -> 
            com.unimanager.util.ValidationUtil.validateName("J0hn"));
    }
    
    private static void testValidation(String testValue, Runnable validation) {
        try {
            validation.run();
            logger.info("  ✅ Valid: " + testValue);
        } catch (IllegalArgumentException e) {
            logger.info("  ❌ Invalid: " + testValue + " - " + e.getMessage());
        }
    }
    
    private static void shutdown() {
        logger.info("🛑 Initiating system shutdown...");
        
        if (universityService != null) {
            universityService.shutdown();
        }
        
        scanner.close();
        logger.info("👋 UniManager Pro has been shut down successfully");
    }
}    private static void demonstrateDecoratorPattern() {
        logger.info("\n🎨 DECORATOR PATTERN DEMONSTRATION");
        logger.info("=================================");
        
        try {
            var course = universityService.getCourseRepository().findCourseByCode("CS101");
            if (course.isPresent()) {
                var originalCourse = course.get();
                
                // Create decorated courses
                var honorsCourse = new com.unimanager.decorator.HonorsCourseDecorator(originalCourse);
                var onlineCourse = new com.unimanager.decorator.OnlineCourseDecorator(
                    originalCourse, "Zoom", "https://zoom.us/j/123456"
                );
                
                logger.info("📚 Original Course: " + originalCourse.getName() + 
                           " (" + originalCourse.getCredits() + " credits)");
                logger.info("🏅 Honors Course: " + honorsCourse.getName() + 
                           " (" + honorsCourse.getCredits() + " credits)");
                logger.info("💻 Online Course: " + onlineCourse.getName() + 
                           " (Capacity: " + onlineCourse.getMaxCapacity() + ")");
                logger.info("🔗 Online Info: " + onlineCourse.getOnlineInfo());
                
            } else {
                logger.warning("Course CS101 not found for decorator demonstration");
            }
        } catch (Exception e) {
            logger.warning("Decorator demonstration failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateDTOPattern() {
        logger.info("\n📋 DTO PATTERN DEMONSTRATION");
        logger.info("============================");
        
        var studentController = new com.unimanager.controller.StudentController(universityService);
        var courseController = new com.unimanager.controller.CourseController(universityService);
        
        // Get students as DTOs
        var students = studentController.getAllStudents();
        logger.info("👥 STUDENT DTOs (" + students.size() + " students):");
        students.forEach(student -> 
            logger.info("  " + student.getFullName() + " - " + student.getDepartment() + 
                       " - GPA: " + String.format("%.2f", student.getGpa()))
        );
        
        // Get courses as DTOs
        var courses = courseController.getCoursesWithAvailableSeats();
        logger.info("\n📖 COURSE DTOs with available seats (" + courses.size() + " courses):");
        courses.forEach(course -> 
            logger.info("  " + course.getName() + " - " + course.getInstructorName() + 
                       " - Seats: " + course.getAvailableSeats() + "/" + course.getMaxCapacity())
        );
    }
    
    private static void demonstrateControllerLayer() {
        logger.info("\n🎛️ CONTROLLER LAYER DEMONSTRATION");
        logger.info("================================");
        
        var universityController = new com.unimanager.controller.UniversityController(universityService);
        
        // Get dashboard data
        var dashboard = universityController.getUniversityDashboard();
        logger.info("📊 UNIVERSITY DASHBOARD:");
        dashboard.forEach((key, value) -> 
            logger.info("  " + key + ": " + value)
        );
        
        // Demonstrate student performance report
        try {
            var performanceReport = universityController.getStudentPerformanceReport("S001");
            logger.info("\n📈 STUDENT PERFORMANCE REPORT:");
            performanceReport.forEach((key, value) -> 
                logger.info("  " + key + ": " + value)
            );
        } catch (Exception e) {
            logger.warning("Performance report failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateValidation() {
        logger.info("\n✅ VALIDATION DEMONSTRATION");
        logger.info("==========================");
        
        // Test validations
        logger.info("Testing email validation:");
        testValidation("alice@university.edu", () -> 
            com.unimanager.util.ValidationUtil.validateEmail("alice@university.edu"));
        testValidation("invalid-email", () -> 
            com.unimanager.util.ValidationUtil.validateEmail("invalid-email"));
        
        logger.info("Testing name validation:");
        testValidation("John Doe", () -> 
            com.unimanager.util.ValidationUtil.validateName("John Doe"));
        testValidation("J0hn", () -> 
            com.unimanager.util.ValidationUtil.validateName("J0hn"));
    }
    
    private static void testValidation(String testValue, Runnable validation) {
        try {
            validation.run();
            logger.info("  ✅ Valid: " + testValue);
        } catch (IllegalArgumentException e) {
            logger.info("  ❌ Invalid: " + testValue + " - " + e.getMessage());
        }
    }