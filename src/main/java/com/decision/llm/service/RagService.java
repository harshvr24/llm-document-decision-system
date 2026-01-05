package com.decision.llm.service;

import com.decision.llm.llm.LlmClient;
import com.decision.llm.prompt.GroundedPromptBuilder;
import com.decision.llm.service.SimilaritySearchService.ScoredChunk;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private final EmbeddingService embeddingService;
    private final SimilaritySearchService similaritySearchService;
    private final GroundedPromptBuilder promptBuilder;
    private final LlmClient llmClient;

    public RagService(
            EmbeddingService embeddingService,
            SimilaritySearchService similaritySearchService,
            GroundedPromptBuilder promptBuilder,
            LlmClient llmClient
    ) {
        this.embeddingService = embeddingService;
        this.similaritySearchService = similaritySearchService;
        this.promptBuilder = promptBuilder;
        this.llmClient = llmClient;
    }

    public String answer(String question) {
        List<Double> queryEmbedding = embeddingService.embed(question);
        List<ScoredChunk> chunks = similaritySearchService.search(queryEmbedding);


        String prompt = promptBuilder.build(question, chunks);
        return llmClient.generate(prompt);
    }
}
