package com.spring.doc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.doc.entity.Document;

public interface DocumentRepo extends JpaRepository<Document, Long> {
	
	

}
