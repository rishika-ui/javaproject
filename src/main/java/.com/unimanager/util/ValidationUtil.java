package com.unimanager.util;

import java.util.regex.Pattern;

public class ValidationUtil {
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern NAME_PATTERN = 
        Pattern.compile("^[a-zA-Z\\s]+$");
    private static final Pattern ID_PATTERN = 
        Pattern.compile("^[A-Za-z0-9_-]+$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name).matches() && name.length() >= 2;
    }

    public static boolean isValidId(String id) {
        return id != null && ID_PATTERN.matcher(id).matches() && id.length() >= 1;
    }

    public static boolean isValidGPA(double gpa) {
        return gpa >= 0.0 && gpa <= 4.0;
    }

    public static boolean isValidScore(double score, double maxScore) {
        return score >= 0 && maxScore > 0 && score <= maxScore;
    }

    public static boolean isValidCourseCode(String courseCode) {
        return courseCode != null && courseCode.matches("^[A-Z]{2,4}\\d{3}$");
    }

    public static void validateEmail(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }

    public static void validateName(String name) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Invalid name: " + name);
        }
    }

    public static void validateId(String id) {
        if (!isValidId(id)) {
            throw new IllegalArgumentException("Invalid ID format: " + id);
        }
    }

    public static void validateGPA(double gpa) {
        if (!isValidGPA(gpa)) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0: " + gpa);
        }
    }
}
