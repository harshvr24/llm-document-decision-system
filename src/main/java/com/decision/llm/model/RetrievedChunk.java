package com.decision.llm.model;

public record RetrievedChunk(
        String chunkId,
        String content,
        double score
) {}
