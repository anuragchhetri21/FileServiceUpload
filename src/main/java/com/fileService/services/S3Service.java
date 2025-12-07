package com.fileService.services;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service{
	
//	private final S3Client s3Client;
//	
//	@Value("${aws.s3.bucket-name}")
//	private String bucket;
//	
//	public S3Service(S3Client s3Client) {
//		this.s3Client=s3Client;
//	}
//	
//	public String uploadFile(MultipartFile multipartFile) {
//		String key ="excel-uploads/"+Instant.now().toEpochMilli()+"-"+multipartFile.getOriginalFilename();
//		try {PutObjectRequest putObjectRequest = PutObjectRequest.builder()
//				.bucket(bucket)
//				.key(key)
//				.contentType(multipartFile.getContentType())
//				.acl(ObjectCannedACL.PUBLIC_READ)
//				.build(); 
//		s3Client.putObject(putObjectRequest, RequestBody.fromBytes(multipartFile.getBytes()) );
//			
//		} catch (Exception e) {
//			e.printStackTrace(); 
//		}
//		return key;
//	}
	
}
