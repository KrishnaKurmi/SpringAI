
package com.example.demo.controller;

import com.example.demo.service.TestCaseGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class TestCaseGeneratorController {

    @Autowired
    private TestCaseGeneratorService testCaseGeneratorService;

    @GetMapping("/testcase/submit")
    public String submitForm() {
        return "testCaseGenerator";
    }

    @PostMapping("/testcase/generate")
    public String generateTestCases(
            @RequestParam("applicationName") String applicationName,
            @RequestParam("featureName") String featureName,
            @RequestParam("featureDescription") String featureDescription,
            @RequestParam("totalTC") String totalTC,
            Model model) {

        model.addAttribute("applicationName", applicationName);
        model.addAttribute("featureName", featureName);
        model.addAttribute("featureDescription", featureDescription);
        model.addAttribute("totalTC", totalTC);

        try {
            List<String> result =
                    testCaseGeneratorService.generateTestCases(
                            applicationName,
                            featureName,
                            featureDescription,
                            totalTC
                    );

            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "testCaseGenerator";
    }
}
