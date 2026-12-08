package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class AIService {
    private final ChatClient chatClient;
    public AIService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String generateWithDefault(String prompt){
        return chatClient.prompt().user(prompt).call().content();
    }

    public String generateWithLowTemperature(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .options(GoogleGenAiChatOptions.builder().temperature(0.1))
                .call()
                .content();
    }
}
