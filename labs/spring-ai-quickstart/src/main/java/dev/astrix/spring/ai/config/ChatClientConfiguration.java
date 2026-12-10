package dev.astrix.spring.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Creates the application ChatClient and centralizes default instructions.
 */
@Configuration(proxyBeanMethods = false)
public class ChatClientConfiguration {

    /**
     * Creates a ChatClient using the provider configured by Spring AI.
     *
     * @param builder auto-configured ChatClient builder
     * @return application ChatClient with default system instructions
     */
    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultSystem("You are a concise technical learning assistant. State uncertainty clearly.")
                .build();
    }
}
