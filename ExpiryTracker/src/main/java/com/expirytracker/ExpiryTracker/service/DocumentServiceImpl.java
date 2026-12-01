package com.expirytracker.ExpiryTracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expirytracker.ExpiryTracker.model.Document;
import com.expirytracker.ExpiryTracker.model.User;
import com.expirytracker.ExpiryTracker.repository.DocumentRepository;
import com.expirytracker.ExpiryTracker.repository.UserRepository;

@Service
public class DocumentServiceImpl implements DocumentService {
	@Autowired
	DocumentRepository documentRepository;
	@Autowired
	UserRepository userRepo;

	@Override
	public Document addDocument(Document document,Long userId) {
		 User user = userRepo.findById(userId)
	                .orElseThrow(() ->
	                    new RuntimeException("User not found"));

	        document.setUser(user);

	        return documentRepository.save(document);	}

	@Override
	public List<Document> getAllDocuments() {
		return documentRepository.findAll();
	}

	@Override
	public Document getDocumentById(Long id) {
		return documentRepository.findById(id).orElseThrow(() -> new RuntimeException("Document not found"));
	}

	@Override
	public Document updateDocument(Document document, Long id) {
		 Document existingDocument = documentRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Document not found"));

	        existingDocument.setDocumentName(document.getDocumentName());
	        existingDocument.setDocumentType(document.getDocumentType());
	        existingDocument.setDocumentNumber(document.getDocumentNumber());
	        existingDocument.setIssueDate(document.getIssueDate());
	        existingDocument.setExpiryDate(document.getExpiryDate());

	        return documentRepository.save(existingDocument);
	}

	@Override
	public void deleteDocument(Long id) {
		documentRepository.deleteById(id);
	}

	@Override
	public List<Document> getDocumentsByUser(Long userId) {
		return documentRepository.findByUserId(userId);	}

	@Override
	public List<Document> getExpiredDocuments() {
		return documentRepository.findByExpiryDateBefore(LocalDate.now());
	}

	@Override
	public List<Document> getExpiringSoonDocuments() {
		LocalDate today = LocalDate.now();

        return documentRepository.findByExpiryDateBetween(
                today.plusDays(1),
                today.plusDays(30)
        );
	}

	@Override
	public List<Document> getValidDocuments() {
		 return documentRepository.findByExpiryDateAfter(
	                LocalDate.now().plusDays(30)
	        );
	}

	@Override
	public List<Document> searchDocumentsByType(String type) {
		return documentRepository.findByDocumentTypeContainingIgnoreCase(type);
	}

}
