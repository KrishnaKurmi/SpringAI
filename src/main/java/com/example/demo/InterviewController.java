package com.example.demo;

import com.example.demo.service.InterviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/interview")
public class InterviewController {
    private final InterviewService interviewService;
    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping
    public String interview() {
        return "interview-question";
    }

    @PostMapping("/generate")
    public String generateQuestion(Model model, @RequestParam(required = false) String technology, @RequestParam(required = false) String difficulty) {
        if(technology.isBlank() || difficulty.isBlank()) {
            model.addAttribute("error", "Please fill both technology and difficulty");
            return "interview-question";
        }

        String questions= interviewService.generateQuestion(technology, difficulty);
        model.addAttribute("questions", questions);
        model.addAttribute("difficulty", difficulty);
        model.addAttribute("technology", technology);
        return "interview-question";

    }
}
