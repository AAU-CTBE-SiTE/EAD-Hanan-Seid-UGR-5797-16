package com.hanan.springailab.controller;

import com.hanan.springailab.service.AiChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AiChatControllerTest {
    private AiChatService aiChatService;
    private AiChatController controller;

    @BeforeEach
    void setUp() {
        aiChatService = mock(AiChatService.class);
        controller = new AiChatController(aiChatService);
    }

    @Test
    void getChatReturnsPromptAndAiResponse() {
        when(aiChatService.chat("Explain Spring Boot"))
                .thenReturn("Spring Boot simplifies Java applications.");

        var result = controller.chatGet("Explain Spring Boot");

        assertEquals(200, result.getStatusCode().value());
        assertNotNull(result.getBody());
        assertEquals("Explain Spring Boot", result.getBody().prompt());
        assertEquals("Spring Boot simplifies Java applications.", result.getBody().response());
        verify(aiChatService).chat("Explain Spring Boot");
    }

    @Test
    void postChatReturnsPromptAndAiResponse() {
        when(aiChatService.chat("What is Spring AI?"))
                .thenReturn("It connects applications to AI models.");

        var result = controller.chatPost(new AiChatController.ChatRequest("What is Spring AI?"));

        assertEquals(200, result.getStatusCode().value());
        assertNotNull(result.getBody());
        assertEquals("What is Spring AI?", result.getBody().prompt());
        assertEquals("It connects applications to AI models.", result.getBody().response());
    }

    @Test
    void getChatRejectsBlankPrompt() {
        var result = controller.chatGet("   ");
        assertEquals(400, result.getStatusCode().value());
        verifyNoInteractions(aiChatService);
    }

    @Test
    void postChatRejectsNullOrBlankPrompt() {
        var nullResult = controller.chatPost(null);
        var blankResult = controller.chatPost(new AiChatController.ChatRequest("  "));
        assertEquals(400, nullResult.getStatusCode().value());
        assertEquals(400, blankResult.getStatusCode().value());
        verifyNoInteractions(aiChatService);
    }
}
