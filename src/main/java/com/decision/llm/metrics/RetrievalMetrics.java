package com.decision.llm.metrics;

import com.decision.llm.service.SimilaritySearchService;

import java.util.List;

public class RetrievalMetrics {

    private RetrievalMetrics() {}

    public static double averageSimilarity(List<SimilaritySearchService.ScoredChunk> results) {
        if (results == null || results.isEmpty()) {
            return 0.0;
        }

        return results.stream()
                .mapToDouble(SimilaritySearchService.ScoredChunk::score) // ✅ FIX
                .average()
                .orElse(0.0);
    }

    public static int retrievedCount(List<SimilaritySearchService.ScoredChunk> results) {
        return results == null ? 0 : results.size();
    }
}
