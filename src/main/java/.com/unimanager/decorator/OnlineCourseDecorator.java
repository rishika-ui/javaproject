package com.unimanager.decorator;

import com.unimanager.entity.Course;

public class OnlineCourseDecorator extends CourseDecorator {
    private String platform;
    private String meetingLink;

    public OnlineCourseDecorator(Course course, String platform, String meetingLink) {
        super(course);
        this.platform = platform;
        this.meetingLink = meetingLink;
    }

    @Override
    public String getName() {
        return decoratedCourse.getName() + " [Online]";
    }

    @Override
    public int getMaxCapacity() {
        // Online courses can have more students
        return decoratedCourse.getMaxCapacity() * 2;
    }

    public String getPlatform() {
        return platform;
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    public String getOnlineInfo() {
        return String.format("Platform: %s, Link: %s", platform, meetingLink);
    }
}
