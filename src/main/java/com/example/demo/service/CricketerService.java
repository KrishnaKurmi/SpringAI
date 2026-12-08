package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.Cricketers;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CricketerService {
    private final ChatClient chatClient;
    public CricketerService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

//    public Course generateCourse() {
//        return chatClient.prompt()
//                .user(
//                        """
//                                Suggest a Java Course.
//                                Include the following:
//                                1. Course Name
//                                2. Estimated Course Duration in Hours
//                                3. Difficulty Level of the course
//                                Return the information in above requested Structure.
//                                """
//                ).call()
//                .entity(Course.class);
//    }

    public List<Cricketers> generateMultipleCricketers() {
        return chatClient.prompt()
                .user(
                        """
                                Suggest five cricket bowlers.
                                Include the following for each:
                                1. Name
                                2. Number of Matches Played
                                3. Number of Wickets
                                Return the information as a list of cricketers.
                                """
                ).call()
                .entity(
                        new ParameterizedTypeReference<List<Cricketers>>() {
                        }
                );
    }
}
