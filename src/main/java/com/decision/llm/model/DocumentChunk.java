package com.decision.llm.model;

import java.util.UUID;

public class DocumentChunk {

    private final String documentId;
    private final int pageNumber;
    private final int chunkIndex;
    private final String text;

    public DocumentChunk(String documentId, int pageNumber, int chunkIndex, String text) {
        this.documentId = documentId;
        this.pageNumber = pageNumber;
        this.chunkIndex = chunkIndex;
        this.text = text;
    }

    public String text() { return text; }
    public int pageNumber() { return pageNumber; }
}
