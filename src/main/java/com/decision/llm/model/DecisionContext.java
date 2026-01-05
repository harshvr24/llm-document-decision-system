package com.decision.llm.model;

import java.util.List;

public class DecisionContext {

    private final String userQuery;
    private final List<RetrievedChunk> retrievedChunks;

    public DecisionContext(String userQuery, List<RetrievedChunk> retrievedChunks) {
        this.userQuery = userQuery;
        this.retrievedChunks = retrievedChunks;
    }

    public String getUserQuery() {
        return userQuery;
    }

    public List<RetrievedChunk> getRetrievedChunks() {
        return retrievedChunks;
    }
}
