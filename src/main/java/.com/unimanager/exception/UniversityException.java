package com.unimanager.exception;

public class UniversityException extends Exception {
    private final ErrorCode errorCode;

    public UniversityException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public UniversityException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    public UniversityException(ErrorCode errorCode, String additionalInfo) {
        super(errorCode.getMessage() + ": " + additionalInfo);
        this.errorCode = errorCode;
    }

    public UniversityException(ErrorCode errorCode, String additionalInfo, Throwable cause) {
        super(errorCode.getMessage() + ": " + additionalInfo, cause);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    @Override
    public String toString() {
        return "UniversityException{" +
                "errorCode=" + errorCode +
                ", message='" + getMessage() + '\'' +
                '}';
    }
}