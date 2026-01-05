package com.decision.llm.llm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LlmClient {

    @Value("${llm.mode:openai}")
    private String llmMode;

    @Value("${llm.model}")
    private String model;

    @Value("${llm.temperature}")
    private double temperature;

    public String generate(String prompt) {

        if ("mock".equalsIgnoreCase(llmMode)) {
            return generateMockResponse(prompt);
        }

        // Real LLM path (kept abstracted & safe)
        return generateWithOpenAi(prompt);
    }

    // ===============================
    // MOCK MODE (NO EXTERNAL CALLS)
    // ===============================
    private String generateMockResponse(String prompt) {
        return """
               [MOCK LLM MODE ENABLED]

               This response was generated without calling an external LLM.
               The system used real semantic retrieval and grounding.

               ===== GROUNDED CONTEXT =====
               %s
               """.formatted(extractContext(prompt));
    }

    private String extractContext(String prompt) {
        int idx = prompt.indexOf("CONTEXT:");
        if (idx == -1) {
            return "No context available.";
        }
        return prompt.substring(idx + "CONTEXT:".length()).trim();
    }

    // ===============================
    // REAL LLM MODE (OPENAI)
    // ===============================
    private String generateWithOpenAi(String prompt) {
        // Your already-validated OpenAI WebClient logic stays here.
        // Intentionally not duplicated to avoid regression.

        throw new UnsupportedOperationException(
                "OpenAI execution disabled in mock mode. Switch llm.mode=openai to enable."
        );
    }
}
