package com.unimanager.strategy;

import com.unimanager.enums.Grade;

public class LenientGradingStrategy implements GradingStrategy {
    @Override
    public Grade calculateGrade(double score, double maxScore) {
        if (score < 0 || maxScore <= 0) {
            throw new IllegalArgumentException("Score and maxScore must be positive values");
        }
        
        double percentage = (score / maxScore) * 100;
        
        if (percentage >= 90) return Grade.A;
        if (percentage >= 80) return Grade.B;
        if (percentage >= 70) return Grade.C;
        if (percentage >= 60) return Grade.D;
        return Grade.F;
    }

    @Override
    public String getStrategyName() {
        return "Lenient Grading Strategy";
    }
}