package spring.ai.example.spring_ai_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring.ai.example.spring_ai_demo.service.AIService;

@RestController
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }


    // http://localhost:8082/getData?text=hello
    @GetMapping("/getData")
    public String getAnswerFromAI(@RequestParam("text") String text){
        return aiService.getAnswerFromAI(text);
    }
}
