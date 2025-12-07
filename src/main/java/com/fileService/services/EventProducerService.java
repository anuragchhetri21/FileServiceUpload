package com.fileService.services;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventProducerService {

	private static final String TOPIC = "excel-upload-events";

	private final KafkaTemplate<String, String> kafkaTemplate;

	public EventProducerService(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void sendMessage(String message) {
		kafkaTemplate.send(TOPIC, message);
	}
}
