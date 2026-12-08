package com.example.demo.service;

import com.example.demo.entity.Course;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MultiCourseService {
    private final ChatClient chatClient;
    public MultiCourseService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public Course generateCourse() {
        return chatClient.prompt()
                .user(
                        """
                                Suggest a Java Course.
                                Include the following:
                                1. Course Name
                                2. Estimated Course Duration in Hours
                                3. Difficulty Level of the course
                                Return the information in above requested Structure.
                                """
                ).call()
                .entity(Course.class);
    }

    public List<Course> generateMultipleCourses() {
        return chatClient.prompt()
                .user(
                        """
                                Suggest five Java Courses.
                                Include the following for each:
                                1. Course Name
                                2. Estimated Course Duration in Hours
                                3. Difficulty Level of the course
                                Return the information as a  list of Courses.
                                """
                ).call()
                .entity(
                        new ParameterizedTypeReference<List<Course>>() {
                        }
                );
    }
}
