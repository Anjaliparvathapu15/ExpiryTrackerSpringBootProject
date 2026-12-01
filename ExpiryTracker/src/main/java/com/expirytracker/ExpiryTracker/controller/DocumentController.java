package com.expirytracker.ExpiryTracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expirytracker.ExpiryTracker.model.Document;
import com.expirytracker.ExpiryTracker.service.DocumentService;

@RestController
@RequestMapping("/documents")
public class DocumentController {
	
	    @Autowired
	    DocumentService documentService;

	    // Add Document
	    @PostMapping("/{userId}")
	    public Document addDocument(@RequestBody Document document,
	                                @PathVariable Long userId) {

	        return documentService.addDocument(document, userId);
	    }

	    // Get All Documents
	    @GetMapping
	    public List<Document> getAllDocuments() {

	        return documentService.getAllDocuments();
	    }

	    // Get Document By ID
	    @GetMapping("/{id}")
	    public Document getDocumentById(@PathVariable Long id) {

	        return documentService.getDocumentById(id);
	    }

	    // Update Document
	    @PutMapping("/{id}")
	    public Document updateDocument(@RequestBody Document document,@PathVariable Long id) {

	        return documentService.updateDocument(document,id);
	    }

	    // Delete Document
	    @DeleteMapping("/{id}")
	    public String deleteDocument(@PathVariable Long id) {

	        documentService.deleteDocument(id);

	        return "Document deleted successfully";
	    }

	    // Get Documents By User
	    @GetMapping("/user/{userId}")
	    public List<Document> getDocumentsByUser(@PathVariable Long userId) {

	        return documentService.getDocumentsByUser(userId);
	    }

	    // Get Expired Documents
	    @GetMapping("/expired")
	    public List<Document> getExpiredDocuments() {

	        return documentService.getExpiredDocuments();
	    }

	    // Get Documents Expiring Soon
	    @GetMapping("/expiring-soon")
	    public List<Document> getExpiringSoonDocuments() {

	        return documentService.getExpiringSoonDocuments();
	    }

	    // Get Valid Documents
	    @GetMapping("/valid")
	    public List<Document> getValidDocuments() {

	        return documentService.getValidDocuments();
	    }

	    // Search Documents By Type
	    @GetMapping("/search")
	    public List<Document> searchDocumentsByType(@RequestParam String type) {

	        return documentService.searchDocumentsByType(type);
	    }

}
