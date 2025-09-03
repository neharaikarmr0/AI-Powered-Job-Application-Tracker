package com.spring.AI_Powered_Job_Application_Tracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class secureEndpointTest {
	
	@GetMapping("/secure")
	public String secure() {
		return "login successful";
	}

}
