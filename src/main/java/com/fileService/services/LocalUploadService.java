package com.fileService.services;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fileService.constant.UploadStatus;
import com.fileService.entity.Uploads;
import com.fileService.repository.UploadRepository;

@Service 
public class LocalUploadService {

	private static final String LOCAL_PATH="C:\\Users\\HP\\OneDrive\\Desktop\\data\\uploadFiles\\";
	private static final Logger log= LoggerFactory.getLogger(LocalUploadService.class);
	private final EventProducerService eventProducerService;
	private final UploadRepository uploadRepository;
	
	public LocalUploadService(EventProducerService eventProducerService,UploadRepository uploadRepository) {
		this.uploadRepository=uploadRepository;
		this.eventProducerService= eventProducerService;
	}
	
	public String uploadFile(MultipartFile file) throws IOException {
		try(BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(LOCAL_PATH+file.getOriginalFilename()))){
			stream.write(file.getBytes());
			log.info("upload done");
			Uploads uploads = new Uploads();
			uploads.setFileName(file.getOriginalFilename());
			uploads.setS3Bucket("local");
			uploads.setS3Key("local");
			uploads.setStatus(UploadStatus.PROCESSING);
			uploads.setFailureCount(0);
			uploads.setSuccessCount(0);
			uploads.setTotalRecords(0);
			Uploads uploadedFile=	uploadRepository.save(uploads);		
		eventProducerService.sendMessage(uploadedFile.getId()+"_"+file.getOriginalFilename());
		}
		return UUID.randomUUID().toString();
	}

}
