package com.unimanager.strategy;

import com.unimanager.enums.Grade;

public interface GradingStrategy {
    Grade calculateGrade(double score, double maxScore);
    String getStrategyName();
}