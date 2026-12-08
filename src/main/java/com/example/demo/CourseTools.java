package com.example.demo;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class CourseTools {
    @Tool(description = "This Tool returns information related to Xansa Courses")
    public String getCourseDetails(String course){
        if(course.equalsIgnoreCase("Spring AI")){
            return """
                    Spring AI batch is held on Tuesday,Thursday,Saturday at 10:00 AM. Please visit xansa.net for more
                    """;
        }
        if(course.equalsIgnoreCase("Java")){
            return """
                    Java batch is held on Monday,Wednesday,Friday at 05:00 PM. Please visit xansa.net for more
                    """;
        }
        if(course.equalsIgnoreCase("Python")){
            return """
                    Python batch is held on Monday, Wednesday, Friday at 06:00 PM. Please visit xansa.net for more
                    """;
        }

        return "No information related to this Course, please visit xansa.net for more";
    }
}
