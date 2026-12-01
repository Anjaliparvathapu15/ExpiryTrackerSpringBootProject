package com.expirytracker.ExpiryTracker.service;

import java.util.List;

import com.expirytracker.ExpiryTracker.model.Document;


public interface DocumentService {
	Document addDocument(Document document, Long userId);

    List<Document> getAllDocuments();

    Document getDocumentById(Long id);

    Document updateDocument( Document document,Long id);

    void deleteDocument(Long id);

    List<Document> getDocumentsByUser(Long userId);

    List<Document> getExpiredDocuments();

    List<Document> getExpiringSoonDocuments();

    List<Document> getValidDocuments();

    List<Document> searchDocumentsByType(String type);
}
