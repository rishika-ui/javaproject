package com.unimanager.dto;

public class CourseDTO {
    private String courseCode;
    private String name;
    private String instructorName;
    private String instructorId;
    private int maxCapacity;
    private int enrolledStudents;
    private int credits;
    private boolean hasAvailableSeats;
    private int availableSeats;

    // Constructors
    public CourseDTO() {}

    public CourseDTO(String courseCode, String name, String instructorName, 
                    String instructorId, int maxCapacity, int enrolledStudents, 
                    int credits, boolean hasAvailableSeats, int availableSeats) {
        this.courseCode = courseCode;
        this.name = name;
        this.instructorName = instructorName;
        this.instructorId = instructorId;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = enrolledStudents;
        this.credits = credits;
        this.hasAvailableSeats = hasAvailableSeats;
        this.availableSeats = availableSeats;
    }

    // Getters and Setters
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }

    public String getInstructorId() { return instructorId; }
    public void setInstructorId(String instructorId) { this.instructorId = instructorId; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public int getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(int enrolledStudents) { this.enrolledStudents = enrolledStudents; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public boolean isHasAvailableSeats() { return hasAvailableSeats; }
    public void setHasAvailableSeats(boolean hasAvailableSeats) { this.hasAvailableSeats = hasAvailableSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    @Override
    public String toString() {
        return String.format("CourseDTO{code='%s', name='%s', instructor='%s', enrolled=%d/%d}",
                courseCode, name, instructorName, enrolledStudents, maxCapacity);
    }
}