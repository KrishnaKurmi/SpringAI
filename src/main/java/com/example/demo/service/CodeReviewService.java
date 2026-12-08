package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CodeReviewService {

    private final ChatClient chatClient;

    private final ListOutputConverter listOutputConverter;

    public CodeReviewService(ChatClient chatClient) {
        this.chatClient = chatClient;
        this.listOutputConverter = new ListOutputConverter(
                new DefaultConversionService()
        );
    }

    public List<String> reviewCode(String code) {
        String formatInstructions = listOutputConverter.getFormat();
        String aiResponse = chatClient.prompt()
                .user(u-> u.text("""
                        You are an experienced multi language code reviewer.
                        Check the syntax provided by the user and identify the language.
                        Identify the most important improvements related to:
                        1. Code Quality
                        2. Naming conventions
                        3. Exception Handling
                        4. Performance
                        5. Readability
                        6. Best Practices
                        Program Source Code:
                        {code}
                        Instructions :
                        
                        Provide a maximum of 8 suggestions.
                        Do not repeat suggestions
                        Do not invent problem that is not present
                        If code is already good, mention useful improvements only where applicable
                        Do not include numbering
                        Do not include any markdown fencing
                        Return only the list of suggestions
                        
                        Follow these format instructions:
                        {instruction}
                        """).param("code",code)
                        .param("instruction",formatInstructions)
                ).call().content();
        return listOutputConverter.convert(aiResponse);
    }
}
