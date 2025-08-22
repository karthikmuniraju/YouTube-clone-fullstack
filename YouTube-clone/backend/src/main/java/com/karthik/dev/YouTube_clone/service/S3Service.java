package com.karthik.dev.YouTube_clone.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;


import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class S3Service implements FileService {
	
	private static final String BUCKET_NAME = "youvideouploadbucket";
	
	private final AmazonS3Client awsS3Client;
	
	@Override
	public String uploadFile(MultipartFile file) {
		// Upload file top AWS S3
		
		//Prepare a key for file 
		var filenameExtention= StringUtils.getFilenameExtension(file.getOriginalFilename());
		
		var key=UUID.randomUUID().toString()+"."+filenameExtention;
		
		var metadata=new ObjectMetadata();
		metadata.setContentLength(file.getSize());
		metadata.setContentType(file.getContentType()); 
		
		try {
			awsS3Client.putObject(BUCKET_NAME, key,file.getInputStream(),metadata );
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"An Exception Occured While uploading the vide");
		}
		
		awsS3Client.setObjectAcl(BUCKET_NAME,key,CannedAccessControlList.PublicRead);
		
		return awsS3Client.getResourceUrl(BUCKET_NAME, key);
		
	}
}
