package spring.ai.example.spring_ai_demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {
    private final ChatClient chatClient;
    public AIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getAnswerFromAI(String text) {
        return chatClient.prompt()
                .user(text)
                .call()
                .content();
    }
}
