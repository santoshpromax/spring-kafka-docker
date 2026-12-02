package com.springboot.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
	
	
	
	@KafkaListener(topics="${spring.kafka.topic.name}", groupId ="my-group")
	public void consumeMessage(String message)
	{
		System.out.println("consumed mesage " + message);
	}

}
