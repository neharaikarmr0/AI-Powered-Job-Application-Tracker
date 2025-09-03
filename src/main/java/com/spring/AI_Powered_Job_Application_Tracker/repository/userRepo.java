package com.spring.AI_Powered_Job_Application_Tracker.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.AI_Powered_Job_Application_Tracker.model.users;

@Repository
public interface userRepo extends JpaRepository<users, Long>{

	users findByEmail(String email);
	
	users findByPhoneNo(String phone_no);
}

