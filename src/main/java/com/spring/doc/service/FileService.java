package com.spring.doc.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.spring.doc.entity.File;
import com.spring.doc.repo.FileRepo;

@Service
public class FileService {
	
	@Autowired
	FileRepo fileRepo;

	public Long upload(MultipartFile data) throws IOException {
		
		File dt=new File();
		
		dt.setData(data.getBytes());
		
		fileRepo.save(dt);
		
		return dt.getId();
		
		
		
	}

	public byte[] download(long id) {
		
		File data=fileRepo.findById(id)
				.orElseThrow(()->new RuntimeException("File Not Found with ID "+id));
		
		return data.getData();
		
	}

}
