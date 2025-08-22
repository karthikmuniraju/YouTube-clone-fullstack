package com.karthik.dev.YouTube_clone.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

	String uploadFile(MultipartFile file);
	
}
