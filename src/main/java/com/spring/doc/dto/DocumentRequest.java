package com.spring.doc.dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;

public class DocumentRequest {
	
	
	@NotNull
	private String title;
	
	private String description;
	
	private String filename;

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

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	

}
