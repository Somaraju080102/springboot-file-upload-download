package com.spring.doc.controller;

import java.awt.PageAttributes.MediaType;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.spring.doc.service.FileService;

@RestController
@RequestMapping("/file")
public class FileController {
	
	
	@Autowired
	FileService fileService;
	
	@GetMapping
	public String getMessage() {
		System.out.println("Method is calling ?");

		return "Hello World";
		
	}
	
	@PostMapping("/upload")
	public String uploadFile(@RequestParam("file")MultipartFile data) throws IOException {
		
		
		Long upload = fileService.upload(data);
		
		return "File Saved Succesfully "+upload;
			
	}
	
	
	@GetMapping("/{id}/download")
	public ResponseEntity<byte[]> downloadFile(@PathVariable long id){
		
		System.out.println("Method is calling ?");
		
		byte[] download = fileService.download(id);
		
		return ResponseEntity.ok()
		        .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"file_" + id + "\"")
		        .contentType(org.springframework.http.MediaType.APPLICATION_OCTET_STREAM)
		        .body(download);

		
		
	}

	
	

}
