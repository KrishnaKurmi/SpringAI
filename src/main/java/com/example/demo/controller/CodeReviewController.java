package com.example.demo.controller;

import com.example.demo.service.CodeReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CodeReviewController {
    @Autowired
    private CodeReviewService codeReviewService;

    @GetMapping("/code/submit")
    public String submitCode(Model model) {
        return "codeReview";
    }

    @PostMapping("/code/review")
    public String reviewCode(@RequestParam(required = false) String code, Model model) {
        model.addAttribute("code", code);
        if (code == null || code.isBlank()) {
            model.addAttribute("error", "Please enter a valid code");
            return "codeReview";
        }
        try{
            List<String> result = codeReviewService.reviewCode(code);
            model.addAttribute("result", result);
        }
        catch (Exception e){
            model.addAttribute("error", e.getMessage());
        }

        return "codeReview";
    }
}
