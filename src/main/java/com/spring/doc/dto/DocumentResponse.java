package com.spring.doc.dto;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;


public class DocumentResponse {
	
	private Long id;
	
	private String title;
	
	private String description;
	
	private String downloadUrl;
	
	public DocumentResponse(Long id, String title, String description, String downloadUrl, LocalDateTime uploadedAt) {
	    this.id = id;
	    this.title = title;
	    this.description = description;
	    this.downloadUrl = downloadUrl;
	    this.uploadedAt = uploadedAt;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDownloadUrl() {
		return downloadUrl;
	}

	public void setDownloadUrl(String downloadUrl) {
		this.downloadUrl = downloadUrl;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	private LocalDateTime uploadedAt;
	

}
