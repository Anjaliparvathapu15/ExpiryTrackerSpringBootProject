package com.expirytracker.ExpiryTracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expirytracker.ExpiryTracker.model.Document;
@Repository
public interface DocumentRepository extends JpaRepository<Document,Long>{
	
	List<Document> findByUserId(Long userId);

    List<Document> findByDocumentTypeContainingIgnoreCase(String type);

    List<Document> findByExpiryDateBefore(LocalDate date);

    List<Document> findByExpiryDateBetween(
            LocalDate startDate, LocalDate endDate);

    List<Document> findByExpiryDateAfter(LocalDate date);

    boolean existsByDocumentNumber(String documentNumber);

}
