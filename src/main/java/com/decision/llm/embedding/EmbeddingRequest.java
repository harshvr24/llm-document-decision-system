package com.decision.llm.embedding;

import java.util.List;

public class EmbeddingRequest {

    private String model;
    private List<String> input;

    public EmbeddingRequest(String model, List<String> input) {
        this.model = model;
        this.input = input;
    }

    public String getModel() {
        return model;
    }

    public List<String> getInput() {
        return input;
    }
}
