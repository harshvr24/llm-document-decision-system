package com.decision.llm.service;

import com.decision.llm.repository.VectorRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final TextExtractionService textExtractionService;
    private final TextChunkingService textChunkingService;
    private final EmbeddingService embeddingService;
    private final VectorRepository vectorRepository;

    public DocumentService(
            TextExtractionService textExtractionService,
            TextChunkingService textChunkingService,
            EmbeddingService embeddingService,
            VectorRepository vectorRepository
    ) {
        this.textExtractionService = textExtractionService;
        this.textChunkingService = textChunkingService;
        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
    }

    public void ingest(MultipartFile file) {
        String documentId = UUID.randomUUID().toString();
        String text = textExtractionService.extractText(file);
        List<String> chunks = textChunkingService.chunk(text);

        for (String chunk : chunks) {
            List<Double> embedding = embeddingService.embed(chunk);
            vectorRepository.save(
                    UUID.randomUUID().toString(),
                    chunk,
                    documentId,
                    embedding
            );
        }
    }
}
