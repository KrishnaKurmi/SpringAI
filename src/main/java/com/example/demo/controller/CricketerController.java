package com.example.demo.controller;

import com.example.demo.entity.Cricketers;
import com.example.demo.service.CricketerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CricketerController {

    private final CricketerService cricketersService;

    public CricketerController(CricketerService cricketersService) {
        this.cricketersService = cricketersService;
    }

    @GetMapping("/cricketers")
    public String getCricketers(Model model) {
        List<Cricketers> cricketers = cricketersService.generateMultipleCricketers();
        model.addAttribute("cricketers", cricketers);
        return "cricketers";
    }
}
