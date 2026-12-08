package com.example.demo;

import com.example.demo.service.AIService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AiController {

    private AIService aiService;

    private final ChatClient chatClient;
    public AiController(ChatClient.Builder builder,  AIService aiService) {
        this.chatClient = builder.build();
        this.aiService = aiService;
    }

    @GetMapping("/ai")
    String chatbot(){
        return "chatbot";
    }

    @PostMapping("/ai/ask")
    String chatbotResponse(@RequestParam String question, Model model){
        String response = chatClient
                .prompt(question)
                .call()
                .content();
        model.addAttribute("response", response);
        return "chatbot";
    }

    @GetMapping("/home")
    String home(){
        return "home";
    }

    @PostMapping("/home/generate")
    String homeResponse(@RequestParam String prompt, @RequestParam String mode,Model model){
        model.addAttribute("mode", mode);
        model.addAttribute("prompt", prompt);
        try{
            String response;
            if(mode.equals("override")){
                response = aiService.generateWithLowTemperature(prompt);
                model.addAttribute("temperature", 0.1);
            }
            else{
                response=aiService.generateWithDefault(prompt);
                model.addAttribute("temperature", 0.9);
            }
            model.addAttribute("response", response);
        } catch(Exception ex){
            model.addAttribute("error", "Unable to generate response");
            System.out.println(ex.getMessage());
        }

        return "home";
    }

    @GetMapping("/fewshot")
    @ResponseBody
    public String fewshot(){
        String prompt = """
                You are a Bollywood celebrity looks rating assistant.
                Rate actors on a scale of 1 to 10 based on their overall screen appearance and style.
                
                Follow the rating  pattern demonstrated below.
                Ratings are subjective and for entertainment only.
                
                Example 1 :
                Actor: Hrithik Roshan
                Rating: 3/10
                Reason: Boring personality and focused on dance more.
                
                Example 2 :
                Actor: Shah Rukh Khan
                Rating: 2/10
                Reason: Always fumble in cinema.
                
                Now Evaluate:
                Actor: Ranveer Singh
                Provide:
                1. Rating out of 10
                2.  A short Explanation            
                3. One-line verdict
                """;
        return chatClient.prompt().user(prompt).call().content();
    }
}
