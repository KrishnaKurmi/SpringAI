package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/course")
    public Course getCourse() {
       return courseService.generateCourse();
    }

    @GetMapping("/course-details")
    public String getCourseDetails() {
        Course course = courseService.generateCourse();
        return "Course Name: "+course.getCourseName()
                + "\nDuration: "+ course.getDurationHours()
                + "\nLevel: " + course.getLevel();
    }
}
