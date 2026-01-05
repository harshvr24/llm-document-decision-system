package com.decision.llm.model;

public class Evidence {

    private final String chunkId;
    private final String text;
    private final double similarityScore;

    public Evidence(String chunkId, String text, double similarityScore) {
        this.chunkId = chunkId;
        this.text = text;
        this.similarityScore = similarityScore;
    }

    public String getChunkId() {
        return chunkId;
    }

    public String getText() {
        return text;
    }

    public double getSimilarityScore() {
        return similarityScore;
    }
}
