package com.unimanager.decorator;

import com.unimanager.entity.Course;

public abstract class CourseDecorator extends Course {
    protected Course decoratedCourse;

    public CourseDecorator(Course course) {
        super(course.getCourseCode(), course.getName(), course.getInstructor(), course.getMaxCapacity());
        this.decoratedCourse = course;
    }

    @Override
    public String getName() {
        return decoratedCourse.getName();
    }

    @Override
    public int getCredits() {
        return decoratedCourse.getCredits();
    }

    @Override
    public String toString() {
        return decoratedCourse.toString();
    }
}