package com.example.demo.global;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
//    @ExceptionHandler(Exception.class)
//    public String handleException(Exception e, Model model) {
//        model.addAttribute("error", "Sorry, we can't process this right now, try again!");
//        return "error";
//    }
 
    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(RuntimeException e, Model model) {
        Throwable cause = e.getCause();
        if (cause instanceof RuntimeException) {
            String msg = String.valueOf(cause.getMessage());
            if(msg.contains("API key") || msg.contains("401"))
                model.addAttribute("error", "Invalid API key");
            else if(msg.contains("404"))
                model.addAttribute("error", "Model not found");
            else if(msg.contains("429"))
                model.addAttribute("error", "Rate limit exceeded");
            else
                model.addAttribute("error", msg);
        }
        else model.addAttribute("error", e.getMessage());
        return "error";
    }
}
