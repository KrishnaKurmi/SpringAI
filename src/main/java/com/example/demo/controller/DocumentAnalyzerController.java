package com.example.demo.controller;


import com.example.demo.dto.DocumentRequest;
import com.example.demo.entity.ProductAnalysis;
import com.example.demo.service.DocumentAnalyzerService;
import com.example.demo.service.ProductAnalysisService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class DocumentAnalyzerController {
    private DocumentAnalyzerService service;

    public DocumentAnalyzerController(DocumentAnalyzerService service) {
        this.service = service;
    }

    @GetMapping("/document")
    public String documentAnalyzer() {
        return "document-analyzer";
    }

    @ResponseBody
    @PostMapping("/document/analyze")
    public Map<String, Object> analyzeProduct(@RequestBody DocumentRequest request) {
        System.out.println("Recieved request: " + request);

        if (request == null || request.documentType() == null) {
            throw new IllegalArgumentException("Must Contain a description");
        }

        return service.analyzeDocument(request.documentType(),request.text());
    }
}
