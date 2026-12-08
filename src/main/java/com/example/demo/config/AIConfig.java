package com.example.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {
    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder
    ){
        return builder.defaultOptions(
                GoogleGenAiChatOptions.builder().temperature(0.9)
        ).build();
    }
}
