package com.spring.AI_Powered_Job_Application_Tracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.config.Customizer;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable());
		http.httpBasic(Customizer.withDefaults());
		http.authorizeHttpRequests(authorize -> 
	    authorize.requestMatchers("/registerUser").permitAll()
	             .anyRequest().authenticated()
	);

//		http.authorizeHttpRequests(authorize -> authorize.requestMatchers("/","/registerUser").authenticated());
		//http.addFilterBefore(new MySecurityFilter(),BasicAuthenticationFilter.class);
		return http.build();

	}
}

