package com.decision.llm.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class EmbeddingService {

    public List<Double> embed(String text) {
        Random r = new Random(text.hashCode());
        List<Double> embedding = new ArrayList<>();
        for (int i = 0; i < 384; i++) {
            embedding.add(r.nextDouble());
        }
        return embedding;
    }
}
