package com.decision.llm.service;

import com.decision.llm.model.RetrievedChunk;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DecisionService {

    private final DecisionEngine decisionEngine;

    public DecisionService(DecisionEngine decisionEngine) {
        this.decisionEngine = decisionEngine;
    }

    public RetrievedChunk decide(List<RetrievedChunk> chunks) {
        return decisionEngine.decide(chunks);
    }
}
