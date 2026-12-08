package com.example.demo.service;

import com.example.demo.entity.ProductAnalysis;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class ProductAnalysisService {
    private final ChatClient chatClient;

    private final BeanOutputConverter<ProductAnalysis> converter;

    public ProductAnalysisService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.converter = new BeanOutputConverter<>(ProductAnalysis.class);


        System.out.println("\n======Format Instructions ===========");
        System.out.println(converter.getFormat());
        System.out.println("=====================");
    }


    public ProductAnalysis analyzeProduct(String description) {
        String formatInstructions = converter.getFormat();
        System.out.println("Description : "+description);
        System.out.println("Format : "+formatInstructions);
        String aiResponse = chatClient.prompt()
                .user(u -> u.text("""
                        You are an expert product analyst. Analyze the following Product Description:
                        {description}
                        
                        Identify:
                        1. Product Category
                        2. Key Features
                        3. Target Audience
                        4. Pros
                        5. Cons
                        
                        Base your analysis on the provided description.
                        Do not invent details that are not provided.
                        If information is uncertain, clearly indicate that in relevant field in the format :
                        {format}
                        """).param("description",description)
                        .param("format",formatInstructions)
                ).call().content();

        System.out.println("============= RAW AI RESPONSE =============");
        System.out.println(aiResponse);

        ProductAnalysis analysis = converter.convert(aiResponse);
        System.out.println("============= Converted JAVA OBJECT =============");
        System.out.println(analysis.getCategory());
        System.out.println(analysis.getFeatures());
        System.out.println(analysis.getTargetAudience());
        System.out.println(analysis.getPros());
        System.out.println(analysis.getCons());
        return analysis;
    }



}
