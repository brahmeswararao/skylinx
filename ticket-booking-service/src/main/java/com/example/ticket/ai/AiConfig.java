package com.example.ticket.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }

    @Bean
    ApplicationRunner warnIfNoKey(@Value("${spring.ai.openai.api-key:}") String key) {
        return args -> {
            if (key == null || key.isBlank()) {
                System.err.println("WARNING: OPENAI_API_KEY not set; AI endpoint will return 503.");
            }
        };
    }
}
