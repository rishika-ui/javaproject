package com.unimanager.decorator;

import com.unimanager.entity.Course;

public class HonorsCourseDecorator extends CourseDecorator {
    private static final int HONORS_CREDITS_BONUS = 1;

    public HonorsCourseDecorator(Course course) {
        super(course);
    }

    @Override
    public String getName() {
        return decoratedCourse.getName() + " (Honors)";
    }

    @Override
    public int getCredits() {
        return decoratedCourse.getCredits() + HONORS_CREDITS_BONUS;
    }

    public String getHonorsDescription() {
        return "This is an honors course with additional requirements and extra credit.";
    }
}
