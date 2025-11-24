package com.unimanager.util;

import com.unimanager.entity.Student;

import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class DataProcessor {
    private static final Logger logger = LoggerUtil.getLogger(DataProcessor.class);
    private final ForkJoinPool forkJoinPool;

    public DataProcessor() {
        this.forkJoinPool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
    }

    public DataProcessor(int parallelism) {
        this.forkJoinPool = new ForkJoinPool(parallelism);
    }

    // Parallel processing using ForkJoin framework
    public double calculateAverageGPA(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        
        return forkJoinPool.invoke(new GPACalculationTask(students));
    }

    private static class GPACalculationTask extends RecursiveTask<Double> {
        private static final int THRESHOLD = 100;
        private final List<Student> students;

        GPACalculationTask(List<Student> students) {
            this.students = students;
        }

        @Override
        protected Double compute() {
            if (students.size() <= THRESHOLD) {
                return students.stream()
                        .mapToDouble(Student::getGpa)
                        .average()
                        .orElse(0.0);
            }

            int mid = students.size() / 2;
            GPACalculationTask leftTask = new GPACalculationTask(students.subList(0, mid));
            GPACalculationTask rightTask = new GPACalculationTask(students.subList(mid, students.size()));

            leftTask.fork();
            double rightResult = rightTask.compute();
            double leftResult = leftTask.join();

            return (leftResult + rightResult) / 2;
        }
    }

    // Advanced Stream operations for data analysis
    public void analyzeStudentData(List<Student> students) {
        if (students == null || students.isEmpty()) {
            logger.warning("No student data to analyze");
            return;
        }

        logger.info("=== Student Data Analysis ===");

        // Group students by department and calculate statistics
        students.stream()
                .collect(Collectors.groupingBy(
                    Student::getDepartment,
                    Collectors.summarizingDouble(Student::getGpa)
                ))
                .forEach((dept, stats) -> 
                    logger.info(String.format(
                        "Department: %s - Count: %d, Avg GPA: %.2f, Min: %.2f, Max: %.2f",
                        dept != null ? dept : "Undeclared", 
                        stats.getCount(), stats.getAverage(), stats.getMin(), stats.getMax()
                    ))
                );

        // Find top 3 students using custom comparator
        List<Student> topStudents = students.stream()
                .sorted((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()))
                .limit(3)
                .toList();

        logger.info("Top 3 Students:");
        topStudents.forEach(student -> 
            logger.info(String.format("  %s - GPA: %.2f", student.getFullName(), student.getGpa()))
        );

        // Calculate overall statistics
        double overallAvgGPA = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);

        long studentsWithGoodGPA = students.stream()
                .filter(student -> student.getGpa() >= 3.0)
                .count();

        logger.info(String.format("Overall Statistics: Average GPA: %.2f, Students with GPA >= 3.0: %d/%d (%.1f%%)",
                overallAvgGPA, studentsWithGoodGPA, students.size(), 
                (studentsWithGoodGPA * 100.0 / students.size())));
    }

    public void processInParallel(Runnable task) {
        forkJoinPool.execute(task);
    }

    public void shutdown() {
        forkJoinPool.shutdown();
    }

    public boolean isShutdown() {
        return forkJoinPool.isShutdown();
    }
}