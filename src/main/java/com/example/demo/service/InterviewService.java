package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InterviewService {
    private final ChatClient chatClient;

    public InterviewService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }
     public String generateQuestion(String technology, String difficulty){
        return chatClient.prompt()
                .user(userSpec -> userSpec
                        .text("""
                                Generate 5 MCQ interview questions on the following: 
                                Technology : {technology},
                                Difficulty : {difficulty}.
                                Number the questions from 1, keep the questions appropriate to the specified difficulty.
                                """)
                        .param("technology",technology)
                        .param("difficulty",difficulty))
                .call()
                .content();

     }
}
