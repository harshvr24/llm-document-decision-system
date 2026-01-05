package com.decision.llm.service;

import org.springframework.stereotype.Service;

@Service
public class QueryService {

    private final RagService ragService;

    public QueryService(RagService ragService) {
        this.ragService = ragService;
    }

    public String query(String question) {
        return ragService.answer(question);
    }
}
