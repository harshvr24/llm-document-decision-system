package com.decision.llm.service;

import com.decision.llm.repository.VectorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimilaritySearchService {

    private final VectorRepository vectorRepository;

    public SimilaritySearchService(VectorRepository vectorRepository) {
        this.vectorRepository = vectorRepository;
    }

    public List<ScoredChunk> search(List<Double> queryEmbedding) {
        return vectorRepository.search(queryEmbedding);
    }

    public static record ScoredChunk(
            String chunkId,
            String content,
            double score,
            String documentId
    ) {}
}
