package com.decision.llm.prompt;

import com.decision.llm.service.SimilaritySearchService.ScoredChunk;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GroundedPromptBuilder {

    public String build(String question, List<ScoredChunk> chunks) {

        String context = chunks.stream()
                .map(ScoredChunk::content)
                .collect(Collectors.joining("\n\n"));

        return """
               You are a factual assistant.
               Answer ONLY using the provided context.
               If the answer is not contained in the context, say "I don't know".

               CONTEXT:
               %s

               QUESTION:
               %s
               """.formatted(context, question);
    }
}
