package com.decision.llm.repository;

import com.decision.llm.service.SimilaritySearchService.ScoredChunk;
import com.decision.llm.util.VectorUtils;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class VectorRepository {

    private static class StoredChunk {
        String chunkId;
        String content;
        String documentId;
        List<Double> embedding;

        StoredChunk(String chunkId, String content, String documentId, List<Double> embedding) {
            this.chunkId = chunkId;
            this.content = content;
            this.documentId = documentId;
            this.embedding = embedding;
        }
    }

    private final List<StoredChunk> store = new ArrayList<>();

    public void save(
            String chunkId,
            String content,
            String documentId,
            List<Double> embedding
    ) {
        store.add(new StoredChunk(chunkId, content, documentId, embedding));
    }

    public List<ScoredChunk> search(List<Double> queryEmbedding) {
        return store.stream()
                .map(c -> new ScoredChunk(
                        c.chunkId,
                        c.content,
                        VectorUtils.cosineSimilarity(queryEmbedding, c.embedding),
                        c.documentId
                ))
                .sorted(Comparator.comparingDouble(ScoredChunk::score).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }
}
