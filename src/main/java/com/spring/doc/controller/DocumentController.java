package com.spring.doc.controller;

import java.awt.PageAttributes.MediaType;
import java.io.IOException;
import java.net.http.HttpHeaders;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.spring.doc.dto.DocumentRequest;
import com.spring.doc.dto.DocumentResponse;
import com.spring.doc.entity.Document;
import com.spring.doc.service.DocumentService;

@RestController
@RequestMapping("/doc")
public class DocumentController {
	
	private final DocumentService documentService;
	
	public DocumentController(DocumentService documentService) {
		this.documentService=documentService;
	}
	
	@PostMapping
	public ResponseEntity<DocumentResponse> uploadDocument(
			@ModelAttribute DocumentRequest request,@RequestParam("file") MultipartFile file
			) throws IOException{
		
		DocumentResponse response=documentService.uploadFile(request,file);
		
		
		return ResponseEntity.ok(response);
		
		
	}
	@GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) {
        Document doc = ((Optional<Document>) documentService.getDocument(id))
                .orElseThrow(() -> new RuntimeException("File not found"));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getFilename() + "\"")
                .contentType(MediaType.parseMediaType(doc.getContentType()))
                .body(doc.getData());
    }
	
	
    @GetMapping("/hello")
    public String message() {
    	return "Hello";
    }
	

}
