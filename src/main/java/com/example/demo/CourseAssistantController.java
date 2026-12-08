package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/course-assistant")
public class CourseAssistantController {
    private final ChatClient chatClient;
    private final CourseTools courseTools;
    public CourseAssistantController(ChatClient.Builder builder, CourseTools courseTools) {
        this.chatClient = builder.build();
        this.courseTools = courseTools;
    }

    @GetMapping
    String chatbot(){
        return "course-assistant";
    }

    @PostMapping("/ask")
    String chatbotResponse(@RequestParam String question, Model model){
        String response = chatClient
                .prompt(question)
                .tools(courseTools)
                .call()
                .content();
        model.addAttribute("response", response);
        return "course-assistant";
    }
}
