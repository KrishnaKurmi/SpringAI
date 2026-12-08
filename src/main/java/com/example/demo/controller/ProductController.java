package com.example.demo.controller;


import com.example.demo.entity.ProductAnalysis;
import com.example.demo.service.ProductAnalysisService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    private ProductAnalysisService service;

    public ProductController(ProductAnalysisService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public ProductAnalysis analyzeProduct(@RequestBody ProductRequest request) {
        System.out.println("Recieved request: " + request);

        if (request == null || request.description() == null) {
            throw new IllegalArgumentException("Must Contain a description");
        }

        return service.analyzeProduct(request.description);
    }

    public record  ProductRequest(String description) {
    }
}
