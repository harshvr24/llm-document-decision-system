package com.decision.llm.service;

import org.springframework.stereotype.Service;

@Service
public class LlmService {

    // This class intentionally abstracts the LLM client.
    // Existing OpenAI or LLM integration code should live here.

    public String generateResponse(String prompt) {
        // Existing LLM invocation logic goes here.
        // Example:
        // return openAiClient.complete(prompt);

        return "LLM_RESPONSE_PLACEHOLDER";
    }
}
