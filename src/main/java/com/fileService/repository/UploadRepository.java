package com.fileService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fileService.entity.Uploads;

public interface UploadRepository extends JpaRepository<Uploads, Long> {
	

}
