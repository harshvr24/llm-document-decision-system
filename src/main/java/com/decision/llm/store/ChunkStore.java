package com.decision.llm.store;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Component;

import com.decision.llm.model.DocumentChunk;


@Component
public class ChunkStore {

    private final List<DocumentChunk> chunks = new CopyOnWriteArrayList<>();

    public void saveAll(List<DocumentChunk> newChunks) {
        chunks.addAll(newChunks);
    }

    public List<DocumentChunk> findAll() {
        return chunks;
    }
}
