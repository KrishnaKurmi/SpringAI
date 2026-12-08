package com.example.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.UUID;

@Controller
public class MaxTokenController {

    private final ChatClient chatClient;
    public MaxTokenController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/max-token")
    @ResponseBody
    public String maxToken(Model model) {
        String answer = chatClient.prompt().user("Explain Spring AI only with emojis")
                .options(GoogleGenAiChatOptions.builder())
                .call().content();
        return answer;
    }

    @GetMapping("/max-token-info")
    @ResponseBody
    public String maxTokenInfo() {
        ChatResponse response = chatClient.prompt().user("Explain Spring AI")
                .options(GoogleGenAiChatOptions.builder())
                .call().chatResponse();

        String text = response.getResult().getOutput().getText();
        String finishReason = response.getResult().getMetadata().getFinishReason();
        String model = response.getMetadata().getModel();
        Usage usage = response.getMetadata().getUsage();
        Integer inputTokens = usage.getPromptTokens();
        Integer outputTokens = usage.getCompletionTokens();
        Integer totalTokens = usage.getTotalTokens();

        return "<pre>"
                +"Answer:"+text+"<br>"
                +"Finish Reason:"+finishReason+"<br>"
                +"Model:"+model+"<br>"
                +"InputTokens:"+inputTokens+"<br>"
                +"OutputTokens:"+outputTokens+"<br>"
                +"TotalTokens:"+totalTokens+"<br>"+
                "</pre>";
    }
}
