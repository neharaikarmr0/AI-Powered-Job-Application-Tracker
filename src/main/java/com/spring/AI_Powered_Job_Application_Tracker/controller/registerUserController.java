package com.spring.AI_Powered_Job_Application_Tracker.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.AI_Powered_Job_Application_Tracker.model.users;
import com.spring.AI_Powered_Job_Application_Tracker.service.registerUserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class registerUserController {
	
	private final registerUserService service;
	
	public registerUserController(registerUserService service) {
		this.service = service;
		
	}
	@PostMapping("/registerUser")
	@ResponseBody
	public String registerUser(@RequestBody users u) {
		System.out.println(u.getFullname());
		String result = service.register(u);
		return result;
		
	}
	

}
