package com.spring.AI_Powered_Job_Application_Tracker.config;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.spring.AI_Powered_Job_Application_Tracker.model.users;
import com.spring.AI_Powered_Job_Application_Tracker.repository.userRepo;

@Component
public class MyAuthenticationProvider implements AuthenticationProvider {

	private final userRepo repo;
    private final BCryptPasswordEncoder encoder;

    public MyAuthenticationProvider(userRepo repository, BCryptPasswordEncoder encoder) {
        this.repo = repository;
        this.encoder = encoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String email = authentication.getName();                // login with email
        String rawPassword = authentication.getCredentials().toString();

        Optional<users> userOpt = Optional.of(repo.findByEmail(email));

        if (userOpt.isPresent()) {
            users user = userOpt.get();
            if (encoder.matches(rawPassword, user.getPassword())) {
                return new UsernamePasswordAuthenticationToken(email, rawPassword, List.of());
            } else {
                throw new BadCredentialsException("Invalid password");
            }
        } else {
            throw new BadCredentialsException("User not found");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
}

