package com.example.demo.dto;

public record DocumentRequest(
        String documentType,
        String text
) {
}
