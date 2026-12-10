package dev.astrix.spring.ai.api;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes a minimal ChatClient endpoint for learning purposes.
 * Do not expose this endpoint publicly without authentication, rate limits and input controls.
 */
@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final ChatClient chatClient;

    /**
     * Builds a ChatClient from Spring AI's auto-configured builder.
     *
     * @param builder configured ChatClient builder
     */
    public AssistantController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are a concise technical learning assistant. State uncertainty clearly.")
                .build();
    }

    /**
     * Sends a prompt to the configured chat model.
     *
     * @param request user prompt request
     * @return generated model text
     */
    @PostMapping
    public AssistantResponse ask(@RequestBody AssistantRequest request) {
        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();
        return new AssistantResponse(answer);
    }

    /** User request body. */
    public record AssistantRequest(String message) { }

    /** Model response body. */
    public record AssistantResponse(String answer) { }
}
