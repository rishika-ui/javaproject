package com.unimanager.strategy;

import com.unimanager.enums.Grade;

public class StandardGradingStrategy implements GradingStrategy {
    @Override
    public Grade calculateGrade(double score, double maxScore) {
        if (score < 0 || maxScore <= 0) {
            throw new IllegalArgumentException("Score and maxScore must be positive values");
        }
        
        double percentage = (score / maxScore) * 100;
        
        if (percentage >= 97) return Grade.A_PLUS;
        if (percentage >= 93) return Grade.A;
        if (percentage >= 90) return Grade.A_MINUS;
        if (percentage >= 87) return Grade.B_PLUS;
        if (percentage >= 83) return Grade.B;
        if (percentage >= 80) return Grade.B_MINUS;
        if (percentage >= 77) return Grade.C_PLUS;
        if (percentage >= 73) return Grade.C;
        if (percentage >= 60) return Grade.D;
        return Grade.F;
    }

    @Override
    public String getStrategyName() {
        return "Standard Grading Strategy";
    }
}