package com.springboot.kafka.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.kafka.service.KafkaProducerService;

@RestController
@RequestMapping("/kafka/publish")
public class KafkaController {

	/*
	 * @Autowired private KafkaProducerService producerService;
	 */

	private final KafkaProducerService producerService;

	public KafkaController(KafkaProducerService producerService) {
		
		this.producerService = producerService;
	}
	//this is easy way to test from browser 
	@GetMapping("/{message}")
	public String publishMessgae(@PathVariable String message)
	{
		producerService.sendMessage(message);
		return "Message published successfully ";
		
	}
	@PostMapping
	public String publishMessage( @RequestBody String message)
	{
		producerService.sendMessage(message);
		
		return "message published sccessfully !!" + message;
		
	}
	
	
	
}
