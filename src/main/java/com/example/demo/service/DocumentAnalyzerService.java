package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DocumentAnalyzerService {

    private ChatClient chatClient;
    public DocumentAnalyzerService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public Map<String,Object> analyzeDocument(String documentType, String text){

        Map<String, Object> result = chatClient.prompt()
                .system("""
                        You are an intelligent document analyzer,
                        Analyze the provided document and extract the relevant information. The output fields should depend on the type of document being analyzed.
                        Do not invent information that is not present in the document.
                        Return the result as structured data
                        """)
                .user(u-> u.text("""    
                        Analyze this {documentType}.
                        Document :
                        {text}
                        Extract all relevant information.
                        """).param("documentType",documentType)
                        .param("text",text)).call().entity(new MapOutputConverter());

        return result;
    }
}
