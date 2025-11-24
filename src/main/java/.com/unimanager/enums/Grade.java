package com.unimanager.enums;

public enum Grade {
    A_PLUS(4.0, "A+", "Excellent"),
    A(4.0, "A", "Excellent"),
    A_MINUS(3.7, "A-", "Excellent"),
    B_PLUS(3.3, "B+", "Good"),
    B(3.0, "B", "Good"),
    B_MINUS(2.7, "B-", "Good"),
    C_PLUS(2.3, "C+", "Satisfactory"),
    C(2.0, "C", "Satisfactory"),
    D(1.0, "D", "Poor"),
    F(0.0, "F", "Fail");

    private final double gradePoints;
    private final String letter;
    private final String description;

    Grade(double gradePoints, String letter, String description) {
        this.gradePoints = gradePoints;
        this.letter = letter;
        this.description = description;
    }

    public double getGradePoints() { return gradePoints; }
    public String getLetter() { return letter; }
    public String getDescription() { return description; }

    public static Grade fromPoints(double points) {
        if (points >= 4.0) return A_PLUS;
        if (points >= 3.7) return A;
        if (points >= 3.3) return A_MINUS;
        if (points >= 3.0) return B_PLUS;
        if (points >= 2.7) return B;
        if (points >= 2.3) return B_MINUS;
        if (points >= 2.0) return C_PLUS;
        if (points >= 1.0) return C;
        if (points >= 0.5) return D;
        return F;
    }

    public static Grade fromPercentage(double percentage) {
        if (percentage >= 97) return A_PLUS;
        if (percentage >= 93) return A;
        if (percentage >= 90) return A_MINUS;
        if (percentage >= 87) return B_PLUS;
        if (percentage >= 83) return B;
        if (percentage >= 80) return B_MINUS;
        if (percentage >= 77) return C_PLUS;
        if (percentage >= 73) return C;
        if (percentage >= 60) return D;
        return F;
    }

    @Override
    public String toString() {
        return letter + " (" + description + ")";
    }
}