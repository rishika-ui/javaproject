package com.unimanager.service;

import com.unimanager.config.DatabaseConfig;
import com.unimanager.entity.*;
import com.unimanager.enums.Department;
import com.unimanager.enums.Grade;
import com.unimanager.exception.UniversityException;
import com.unimanager.exception.ErrorCode;
import com.unimanager.observer.EventManager;
import com.unimanager.observer.NotificationService;
import com.unimanager.repository.CourseRepository;
import com.unimanager.repository.StudentRepository;
import com.unimanager.strategy.GradingStrategy;
import com.unimanager.strategy.StandardGradingStrategy;
import com.unimanager.strategy.LenientGradingStrategy;
import com.unimanager.strategy.StrictGradingStrategy;
import com.unimanager.util.DataProcessor;
import com.unimanager.util.LoggerUtil;

import java.util.*;
import java.util.concurrent.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class UniversityService {
    private static final Logger logger = LoggerUtil.getLogger(UniversityService.class);
    private static UniversityService instance;
    
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EventManager eventManager;
    private final ExecutorService executorService;
    private final DataProcessor dataProcessor;
    private GradingStrategy gradingStrategy;
    private final Map<Department, Integer> departmentStatistics;

    private UniversityService() {
        this.studentRepository = StudentRepository.getInstance();
        this.courseRepository = CourseRepository.getInstance();
        this.eventManager = new EventManager("ENROLLMENT", "GRADING", "SYSTEM", "WARNING", "ERROR");
        this.executorService = Executors.newFixedThreadPool(DatabaseConfig.getThreadPoolSize());
        this.dataProcessor = new DataProcessor();
        this.departmentStatistics = new ConcurrentHashMap<>();
        
        initializeGradingStrategy();
        registerObservers();
        initializeDepartmentStatistics();
    }

    public static synchronized UniversityService getInstance() {
        if (instance == null) {
            instance = new UniversityService();
        }
        return instance;
    }

    private void initializeGradingStrategy() {
        String strategyType = DatabaseConfig.getDefaultGradingStrategy();
        switch (strategyType.toUpperCase()) {
            case "LENIENT" -> this.gradingStrategy = new LenientGradingStrategy();
            case "STRICT" -> this.gradingStrategy = new StrictGradingStrategy();
            default -> this.gradingStrategy = new StandardGradingStrategy();
        }
        logger.info("🎯 Using grading strategy: " + gradingStrategy.getStrategyName());
    }

    private void registerObservers() {
        eventManager.subscribe("ENROLLMENT", new NotificationService());
        eventManager.subscribe("GRADING", new NotificationService());
        eventManager.subscribe("SYSTEM", new NotificationService());
        eventManager.subscribe("WARNING", new NotificationService());
        eventManager.subscribe("ERROR", new NotificationService());
        
        logger.info("👀 Registered observers for event types: " + 
                   String.join(", ", eventManager.getSubscriberCount("ENROLLMENT") + " for ENROLLMENT",
                               eventManager.getSubscriberCount("GRADING") + " for GRADING"));
    }

    private void initializeDepartmentStatistics() {
        for (Department dept : Department.values()) {
            departmentStatistics.put(dept, 0);
        }
    }

    public void initializeSystem() {
        logger.info("🚀 Initializing University Management System...");
        eventManager.notify("SYSTEM", "University Management System Initialization Started");
        
        loadSampleData();
        updateDepartmentStatistics();
        
        eventManager.notify("SYSTEM", "University Management System Ready - " + 
                           studentRepository.count() + " students, " + 
                           courseRepository.count() + " courses loaded");
        logger.info("✅ System initialization completed successfully");
    }

    private void loadSampleData() {
        logger.info("📦 Loading sample data...");
        
        try {
            // Create sample professors
            Professor profSmith = new Professor("P001", "John", "Smith", "PROF001");
            profSmith.setDepartment(Department.COMPUTER_SCIENCE);
            profSmith.setSpecialization("Software Engineering");
            profSmith.setSalary(75000);
            
            Professor profJohnson = new Professor("P002", "Sarah", "Johnson", "PROF002");
            profJohnson.setDepartment(Department.MATHEMATICS);
            profJohnson.setSpecialization("Calculus");
            profJohnson.setSalary(72000);

            Professor profBrown = new Professor("P003", "Michael", "Brown", "PROF003");
            profBrown.setDepartment(Department.PHYSICS);
            profBrown.setSpecialization("Quantum Mechanics");
            profBrown.setSalary(78000);

            // Create sample courses
            Course cs101 = new Course("CS101", "Introduction to Programming", profSmith, 30);
            Course cs201 = new Course("CS201", "Data Structures", profSmith, 25);
            Course math201 = new Course("MATH201", "Calculus I", profJohnson, 25);
            Course phy101 = new Course("PHY101", "Classical Physics", profBrown, 20);

            courseRepository.addCourse(cs101);
            courseRepository.addCourse(cs201);
            courseRepository.addCourse(math201);
            courseRepository.addCourse(phy101);

            // Create sample students
            Student student1 = new Student("S001", "Alice", "Williams", "STU001");
            student1.setDepartment(Department.COMPUTER_SCIENCE);
            student1.setEnrollmentYear(2023);
            
            Student student2 = new Student("S002", "Bob", "Wilson", "STU002");
            student2.setDepartment(Department.COMPUTER_SCIENCE);
            student2.setEnrollmentYear(2023);
            
            Student student3 = new Student("S003", "Charlie", "Davis", "STU003");
            student3.setDepartment(Department.MATHEMATICS);
            student3.setEnrollmentYear(2022);
            
            Student student4 = new Student("S004", "Diana", "Miller", "STU004");
            student4.setDepartment(Department.PHYSICS);
            student4.setEnrollmentYear(2023);

            studentRepository.addStudent(student1);
            studentRepository.addStudent(student2);
            studentRepository.addStudent(student3);
            studentRepository.addStudent(student4);

            // Enroll students in courses
            enrollStudent("S001", "CS101");
            enrollStudent("S001", "MATH201");
            enrollStudent("S002", "CS101");
            enrollStudent("S003", "MATH201");
            enrollStudent("S004", "PHY101");

            // Assign some grades
            assignGrade("S001", "CS101", 92.5, 100);
            assignGrade("S001", "MATH201", 88.0, 100);
            assignGrade("S002", "CS101", 76.5, 100);

            logger.info("✅ Sample data loaded: " + studentRepository.count() + 
                       " students, " + courseRepository.count() + " courses");

        } catch (Exception e) {
            logger.severe("❌ Failed to load sample data: " + e.getMessage());
            eventManager.notify("ERROR", "Failed to load sample data: " + e.getMessage());
        }
    }

    // Student Management
    public CompletableFuture<Void> enrollStudentAsync(String studentId, String courseCode) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                enrollStudent(studentId, courseCode);
                return null;
            } catch (UniversityException e) {
                throw new CompletionException(e);
            }
        }, executorService);
    }

    public void enrollStudent(String studentId, String courseCode) throws UniversityException {
        Student student = studentRepository.findStudentById(studentId)
                .orElseThrow(() -> new UniversityException(ErrorCode.STUDENT_NOT_FOUND, "ID: " + studentId));
        
        Course course = courseRepository.findCourseByCode(courseCode)
                .orElseThrow(() -> new UniversityException(ErrorCode.COURSE_NOT_FOUND, "Code: " + courseCode));

        if (student.getEnrolledCourses().contains(course)) {
            throw new UniversityException(ErrorCode.DUPLICATE_ENROLLMENT, 
                student.getFullName() + " in " + course.getName());
        }

        if (course.isFull()) {
            throw new UniversityException(ErrorCode.COURSE_FULL, 
                course.getName() + " (Max: " + course.getMaxCapacity() + ")");
        }

        student.enrollCourse(course);
        eventManager.notify("ENROLLMENT", 
            String.format("%s enrolled in %s (Available seats: %d)", 
                student.getFullName(), course.getName(), course.getAvailableSeats()));
        
        logger.info("✅ Enrollment successful: " + student.getFullName() + " → " + course.getName());
    }

    // Grade Management
    public void assignGrade(String studentId, String courseCode, double score, double maxScore) {
        try {
            Student student = studentRepository.findStudentById(studentId)
                    .orElseThrow(() -> new UniversityException(ErrorCode.STUDENT_NOT_FOUND));
            
            Course course = courseRepository.findCourseByCode(courseCode)
                    .orElseThrow(() -> new UniversityException(ErrorCode.COURSE_NOT_FOUND));

            if (!student.getEnrolledCourses().contains(course)) {
                throw new UniversityException(ErrorCode.INVALID_OPERATION, 
                    "Student not enrolled in course");
            }

            Grade grade = calculateGrade(score, maxScore);
            student.assignGrade(course, grade);
            
            eventManager.notify("GRADING",
                String.format("%s received %s in %s (Score: %.1f/%.1f)", 
                    student.getFullName(), grade.getLetter(), course.getName(), score, maxScore));
            
            logger.info("📊 Grade assigned: " + student.getFullName() + " - " + 
                       course.getName() + ": " + grade.getLetter());

        } catch (UniversityException e) {
            logger.warning("⚠️ Failed to assign grade: " + e.getMessage());
            eventManager.notify("ERROR", "Grade assignment failed: " + e.getMessage());
        }
    }

    // Analytics and Reporting
    public List<Student> getTopPerformingStudents(int count) {
        return studentRepository.findTopPerformingStudents(count);
    }

    public Map<Department, Double> getDepartmentAverageGPAs() {
        return studentRepository.getAllStudents().stream()
                .filter(student -> student.getDepartment() != null && student.getGpa() > 0)
                .collect(Collectors.groupingBy(
                    Student::getDepartment,
                    Collectors.averagingDouble(Student::getGpa)
                ));
    }

    public Map<String, Object> getSystemStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalStudents", studentRepository.count());
        stats.put("totalCourses", courseRepository.count());
        stats.put("averageGPA", dataProcessor.calculateAverageGPA(studentRepository.getAllStudents()));
        stats.put("departmentStats", getDepartmentStatistics());
        stats.put("coursesWithAvailableSeats", courseRepository.findCoursesWithAvailableSeats().size());
        stats.put("topPerformingStudent", getTopPerformingStudents(1).stream().findFirst().orElse(null));
        
        return stats;
    }

    private void updateDepartmentStatistics() {
        for (Department dept : Department.values()) {
            int count = studentRepository.findStudentsByDepartment(dept).size();
            departmentStatistics.put(dept, count);
        }
    }

    private Map<Department, Integer> getDepartmentStatistics() {
        return new HashMap<>(departmentStatistics);
    }

    // Strategy Pattern Methods
    public void setGradingStrategy(GradingStrategy gradingStrategy) {
        this.gradingStrategy = gradingStrategy;
        logger.info("🔄 Grading strategy changed to: " + gradingStrategy.getStrategyName());
        eventManager.notify("SYSTEM", "Grading strategy updated to: " + gradingStrategy.getStrategyName());
    }

    public Grade calculateGrade(double score, double maxScore) {
        return gradingStrategy.calculateGrade(score, maxScore);
    }

    public String getCurrentGradingStrategy() {
        return gradingStrategy.getStrategyName();
    }

    // Advanced Data Processing
    public void performComprehensiveAnalysis() {
        logger.info("📈 Performing comprehensive data analysis...");
        dataProcessor.analyzeStudentData(studentRepository.getAllStudents());
        
        // Run analysis in background
        dataProcessor.processInParallel(() -> {
            double avgGPA = dataProcessor.calculateAverageGPA(studentRepository.getAllStudents());
            logger.info("🔍 Background analysis complete - Average GPA: " + String.format("%.2f", avgGPA));
        });
    }

    // System Management
    public void shutdown() {
        logger.info("🛑 Shutting down University Service...");
        eventManager.notify("SYSTEM", "University Service shutting down");
        
        executorService.shutdown();
        dataProcessor.shutdown();
        
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
            logger.info("✅ University Service shutdown completed");
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
            logger.severe("❌ Service shutdown interrupted");
        }
    }

    // Getters for repositories (for testing and external access)
    public StudentRepository getStudentRepository() {
        return studentRepository;
    }

    public CourseRepository getCourseRepository() {
        return courseRepository;
    }

    public EventManager getEventManager() {
        return eventManager;
    }

    public boolean isRunning() {
        return !executorService.isShutdown() && !executorService.isTerminated();
    }
}
