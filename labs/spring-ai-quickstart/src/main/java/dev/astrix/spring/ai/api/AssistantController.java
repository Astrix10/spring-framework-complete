package dev.astrix.spring.ai.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes a minimal ChatClient endpoint for learning purposes.
 *
 * <p>Do not expose this endpoint publicly without authentication, authorization,
 * rate limits, provider quotas, monitoring, and tool-specific access controls.</p>
 */
@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final ChatClient chatClient;

    /**
     * Creates the controller with the configured Spring AI client.
     *
     * @param chatClient provider-backed chat client
     */
    public AssistantController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Sends a validated prompt to the configured chat model.
     *
     * @param request validated user prompt request
     * @return generated model text
     */
    @PostMapping
    public AssistantResponse ask(@Valid @RequestBody AssistantRequest request) {
        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();
        return new AssistantResponse(answer);
    }

    /**
     * User request body. The character limit is an API safety bound, not a token limit.
     *
     * @param message non-blank prompt, up to 4,000 characters
     */
    public record AssistantRequest(
            @NotBlank
            @Size(max = 4_000)
            String message) {
    }

    /**
     * Response body containing the model's returned text.
     *
     * @param answer generated answer
     */
    public record AssistantResponse(String answer) {
    }
}
