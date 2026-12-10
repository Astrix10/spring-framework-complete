package dev.astrix.spring.ai.api;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Proves invalid prompts are rejected at the HTTP boundary before a model call.
 */
@SpringBootTest(properties = "spring.ai.openai.api-key=test-key-for-validation-tests")
@AutoConfigureMockMvc
class AssistantControllerValidationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ChatClient chatClient;

    @Test
    void rejectsBlankPromptBeforeCallingTheModel() throws Exception {
        mockMvc.perform(post("/api/assistant")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"message":"   "}
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(chatClient);
    }

    @Test
    void rejectsPromptLongerThanFourThousandCharacters() throws Exception {
        String longMessage = "x".repeat(4_001);
        String requestJson = "{\"message\":\"" + longMessage + "\"}";

        mockMvc.perform(post("/api/assistant")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(chatClient);
    }
}
