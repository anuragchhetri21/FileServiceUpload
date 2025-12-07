package com.fileService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fileService.services.LocalUploadService;
import com.fileService.services.S3Service;

@RestController
@RequestMapping("/file/")
@CrossOrigin(origins = "*") // adjust for your React URL
public class UploadController {

	 
	private final S3Service s3Service;
	private final LocalUploadService localUploadService;
	
	public UploadController(S3Service s3Service, LocalUploadService localUploadService) {
		this.s3Service=s3Service;
		this.localUploadService=localUploadService;
	}
	
	@PostMapping("upload")
	public ResponseEntity<?>uploadFile(MultipartFile file){
		try {
			if(file.isEmpty()) {
		        return ResponseEntity.badRequest().body("File is empty");
			}
			String key = localUploadService.uploadFile(file);
//			String key="no-key";
			  String fileUrl = "https://" + "your-bucket-name" + ".s3.amazonaws.com/" + key;
			return ResponseEntity.ok(new UploadResponse(key, fileUrl));
		} catch (Exception e) {
			return null;
		}
	}
	 static class UploadResponse {
	        public String key;
	        public String url;

	        public UploadResponse(String key, String url) {
	            this.key = key;
	            this.url = url;
	        }
	    }
}
