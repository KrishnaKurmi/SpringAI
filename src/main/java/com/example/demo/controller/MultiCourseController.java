package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.service.MultiCourseService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MultiCourseController {
    private MultiCourseService courseService;

    public MultiCourseController(MultiCourseService courseService) {
        this.courseService = courseService;
    }

    @RequestBody
    @GetMapping("/course-multiple")
    public List<Course> getCourse() {
       return courseService.generateMultipleCourses();
    }

    @GetMapping("/generate-courses")
    public String getCourse(Model model) {
        List<Course> courses = courseService.generateMultipleCourses();
        model.addAttribute("courses", courses);
        return "courses";
    }

//    @GetMapping("/course-details")
//    public String getCourseDetails() {
//        Course course = courseService.generateCourse();
//        return "Course Name: "+course.getCourseName()
//                + "\nDuration: "+ course.getDurationHours()
//                + "\nLevel: " + course.getLevel();
//    }
}
