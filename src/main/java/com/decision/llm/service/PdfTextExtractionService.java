package com.decision.llm.service;

import com.decision.llm.model.PageText;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PdfTextExtractionService {

    private static final Logger log =
            LoggerFactory.getLogger(PdfTextExtractionService.class);

    public List<PageText> extract(InputStream pdfStream) {
        List<PageText> pages = new ArrayList<>();
        String documentId = UUID.randomUUID().toString();

        try (PDDocument document = PDDocument.load(pdfStream)) {
            PDFTextStripper stripper = new PDFTextStripper();
            int pageCount = document.getNumberOfPages();

            log.info("PDF loaded | pages={}", pageCount);

            for (int page = 1; page <= pageCount; page++) {
                stripper.setStartPage(page);
                stripper.setEndPage(page);

                String text = normalize(stripper.getText(document));

                if (!text.isBlank()) {
                    pages.add(new PageText(documentId, page, text));
                }
            }
        } catch (Exception e) {
            log.error("PDF extraction failed", e);
            throw new RuntimeException("Failed to extract text from PDF");
        }

        if (pages.isEmpty()) {
            throw new RuntimeException("PDF contains no extractable text");
        }

        log.info("PDF extraction completed | extractedPages={}", pages.size());
        return pages;
    }

    private String normalize(String text) {
        return text
                .replaceAll("\\s+", " ")
                .trim();
    }
}
