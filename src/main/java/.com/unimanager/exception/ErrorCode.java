package com.unimanager.exception;

public enum ErrorCode {
    STUDENT_NOT_FOUND("Student not found"),
    COURSE_NOT_FOUND("Course not found"),
    PROFESSOR_NOT_FOUND("Professor not found"),
    DEPARTMENT_NOT_FOUND("Department not found"),
    DUPLICATE_ENROLLMENT("Student already enrolled in course"),
    COURSE_FULL("Course has reached maximum capacity"),
    INVALID_GRADE("Invalid grade assignment"),
    DATABASE_ERROR("Database operation failed"),
    UNAUTHORIZED_ACCESS("Unauthorized access attempt"),
    INVALID_OPERATION("Invalid operation attempted"),
    DATA_VALIDATION_ERROR("Data validation failed");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}