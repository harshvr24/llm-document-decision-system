package com.decision.llm.service;

import com.decision.llm.model.RetrievedChunk;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DecisionEngine {

    public RetrievedChunk decide(List<RetrievedChunk> chunks) {
        return chunks.stream()
                .max(Comparator.comparingDouble(RetrievedChunk::score))
                .orElseThrow(() -> new RuntimeException("No relevant chunk found"));
    }
}
