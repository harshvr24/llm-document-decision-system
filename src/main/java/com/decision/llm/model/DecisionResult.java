package com.decision.llm.model;

import java.util.List;

public class DecisionResult {

    private final boolean answered;
    private final String response;
    private final double confidenceScore;
    private final ConfidenceLevel confidenceLevel;
    private final List<Evidence> evidence;

    public DecisionResult(
            boolean answered,
            String response,
            double confidenceScore,
            ConfidenceLevel confidenceLevel,
            List<Evidence> evidence
    ) {
        this.answered = answered;
        this.response = response;
        this.confidenceScore = confidenceScore;
        this.confidenceLevel = confidenceLevel;
        this.evidence = evidence;
    }

    public boolean isAnswered() {
        return answered;
    }

    public String getResponse() {
        return response;
    }

    public double getConfidenceScore() {
        return confidenceScore;
    }

    public ConfidenceLevel getConfidenceLevel() {
        return confidenceLevel;
    }

    public List<Evidence> getEvidence() {
        return evidence;
    }
}
