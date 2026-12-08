package com.example.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatbotController {

    private final ChatClient chatClient;

    public ChatbotController(ChatClient.Builder builder) {
        this.chatClient = builder.defaultSystem("You're a chatbot!").build();
    }

    @GetMapping("/with")
    public String get(@RequestParam String question) {
        try{
            return chatClient.prompt().user(question).call().content();
        } catch (Exception e){
            System.out.println(e.getLocalizedMessage());
            return "Sorry, we can't process your request!";
        }
    }

    @GetMapping("/without")
    public String withoutException(@RequestParam String question) {
            return chatClient.prompt().user(question).call().content();
    }
}
