package com.decision.llm.service;

import com.decision.llm.model.Evidence;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PromptBuilder {

    private static final String SYSTEM_PROMPT = """
        You are a document-grounded decision assistant.
        Answer the question using ONLY the provided context.
        Do NOT use any external knowledge.
        If the answer is not explicitly present in the context, respond exactly with:
        "Answer not found in the provided documents."
        Keep the answer concise and factual.
        """;

    public String buildPrompt(String question, List<Evidence> evidence) {
        String context = evidence.stream()
                .map(e -> "- " + e.getText())
                .collect(Collectors.joining("\n"));

        return """
            %s

            Context:
            %s

            Question:
            %s
            """.formatted(SYSTEM_PROMPT, context, question);
    }
}
