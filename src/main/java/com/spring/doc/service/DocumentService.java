package com.spring.doc.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.spring.doc.dto.DocumentRequest;
import com.spring.doc.dto.DocumentResponse;
import com.spring.doc.entity.Document;
import com.spring.doc.repo.DocumentRepo;


@Service
public class DocumentService {

    private final DocumentRepo DocumentRepo;;

    public DocumentService(DocumentRepo DocumentRepo) {
        this.DocumentRepo = DocumentRepo;	
    }

    public DocumentResponse uploadFile(DocumentRequest request, MultipartFile file) throws IOException {
        Document doc = new Document();
        doc.setTitle(request.getTitle());
        doc.setDescription(request.getDescription());
        doc.setFilename(file.getOriginalFilename());
        doc.setContentType(file.getContentType());
        doc.setSize(file.getSize());
        doc.setUploadedAt(LocalDateTime.now());
        doc.setData(file.getBytes());
        
        System.out.println("Title: " + doc.getTitle());
        System.out.println("Size: " + doc.getSize());
        System.out.println("Data length: " + (doc.getData() != null ? doc.getData().length : null));
        documentRepository.save(doc);

        Document saved = DocumentRepo.save(doc);

        return new DocumentResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                "/documents/" + saved.getId() + "/download", // download URL
                saved.getUploadedAt()
        );
    }

    public byte[] downloadFile(Long id) {
        Optional<Document> docOpt = DocumentRepo.findById(id);
        return (byte[]) docOpt.map(Document::getData)
                     .orElseThrow(() -> new RuntimeException("File not found with id " + id));
    }

    public Optional<Document> getDocument(Long id) {
        return DocumentRepo.findById(id);
    }
}
