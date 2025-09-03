package com.spring.AI_Powered_Job_Application_Tracker.service;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.AI_Powered_Job_Application_Tracker.model.users;
import com.spring.AI_Powered_Job_Application_Tracker.repository.userRepo;

@Service
public class registerUserService {

	private final userRepo repo;

    private final BCryptPasswordEncoder encoder;

    public registerUserService(userRepo repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }


	public String register(users u) {
		
		if(repo.findByEmail(u.getEmail())==null && repo.findByPhoneNo(u.getPhoneNo())==null){
	        u.setPassword(encoder.encode(u.getPassword())); // hash password
			if(repo.save(u)!=null) {
				return "User registered successfully!";
			}else {
				return "User is not registered!";
			}
		}else {
			return "Email and Phone No must be unique";
		}
	}

}

