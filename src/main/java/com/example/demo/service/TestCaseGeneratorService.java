
package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseGeneratorService {

    private final ChatClient chatClient;
    private final ListOutputConverter listOutputConverter;

    public TestCaseGeneratorService(ChatClient chatClient) {
        this.chatClient = chatClient;

        this.listOutputConverter = new ListOutputConverter(
                new DefaultConversionService()
        );
    }

    public List<String> generateTestCases(
            String applicationName,
            String featureName,
            String featureDescription,
            String totalTC) {

        String formatInstructions = listOutputConverter.getFormat();

        String aiResponse = chatClient.prompt()
                .user(u -> u.text("""
                        You are an experienced software tester and QA engineer.

                        Your task is to generate professional software test cases
                        based on the application requirements provided by the user.

                        Application Name:
                        {applicationName}

                        Feature Name:
                        {featureName}

                        Feature Description:
                        {featureDescription}

                        Total Test Cases Required:
                        {totalTC}

                        Generate test cases covering relevant testing scenarios:

                        1. Positive test cases
                        2. Negative test cases
                        3. Boundary value test cases
                        4. Edge cases
                        5. Input validation
                        6. Exception handling
                        7. Functional testing
                        8. Security-related scenarios, where applicable

                        Instructions:

                        - Generate exactly the requested number of test cases.
                        - Every test case must be unique.
                        - Do not invent features beyond the given description.
                        - Include a meaningful test case title.
                        - Include test steps.
                        - Include test data wherever applicable.
                        - Include expected results.
                        - Use simple and professional language.
                        - Make test cases practical and executable by a tester.
                        - Do not generate automation code.
                        - Do not include markdown fencing.
                        - Return only the list of test cases.

                        Each test case should contain:
                        Test Case Title:
                        Preconditions:
                        Test Steps:
                        Test Data:
                        Expected Result:

                        Follow these format instructions:
                        {instruction}
                        """)
                        .param("applicationName", applicationName)
                        .param("featureName", featureName)
                        .param("featureDescription", featureDescription)
                        .param("totalTC", totalTC)
                        .param("instruction", formatInstructions)
                )
                .call()
                .content();

        return listOutputConverter.convert(aiResponse);
    }
}
