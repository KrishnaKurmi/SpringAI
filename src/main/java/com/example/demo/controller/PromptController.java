package com.example.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PromptController {
    private final ChatClient chatClient;

    public PromptController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/prompt")
    @ResponseBody
    public String getPrompt() {
        String response = chatClient.prompt()
                .system("""
                        You are a helping AI chatbot that respond with easy and funny answers in Hindi, without markdown text
                        """)
                .user("What is SpringAI")
                .call()
                .content();
        return response;
    }

    @GetMapping("/template")
    @ResponseBody
    public String getTemplate(@RequestParam(required = false) String movie, @RequestParam(required = false) String character, @RequestParam(required = false) String language, @RequestParam(required = false) String tone) {
        String template = """
                Generate a negative review of character from movie on the following: 
                Movie : {movie},
                Character : {character}.
                in {language} and {tone} tone, no markdown text
                """;

        return chatClient.prompt()
                .user(u -> u.text(template)
                        .param("movie",movie)
                        .param("character",character)
                        .param("language",language)
                        .param("tone",tone)
                ).call().content();
    }


    @GetMapping("/dynamic")
    @ResponseBody
    public String getDynamicTemplate(
            @RequestParam(required = false) String technology,
            @RequestParam(required = false) String level,
            @RequestParam(required = false) int count) {

        String instructions = "";

        if(level.equals("beginner")) {
            instructions="Focus on Easy and Friendly Topics";
        }
        else if(level.equals("intermediate")) {
            instructions="Focus on Intermediate Level of Topics";
        }
        else if(level.equals("expert")) {
            instructions="Focus on Advance Level of Topics";
        }

        String prompt = """
                Generate %d interview questions for a %s developer.
                Expereience level : %s
                
                Instructions : %s
                """.formatted(count, technology, level, instructions);

        return chatClient.prompt().user(prompt).call().content();

    }

}

