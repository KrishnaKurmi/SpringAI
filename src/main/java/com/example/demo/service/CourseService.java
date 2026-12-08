package com.example.demo.service;

import com.example.demo.entity.Course;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final ChatClient chatClient;
    public CourseService(ChatClient chatClient) {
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
}
