package com.decision.llm.model;

public class PageText {

    private final String documentId;
    private final int pageNumber;
    private final String text;

    public PageText(String documentId, int pageNumber, String text) {
        this.documentId = documentId;
        this.pageNumber = pageNumber;
        this.text = text;
    }

    public String getDocumentId() {
        return documentId;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public String getText() {
        return text;
    }
}
