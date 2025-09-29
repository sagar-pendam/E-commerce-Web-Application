package com.ecommerce.auth.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.auth.model.Users;
import com.ecommerce.auth.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private JWTService jwtService; 	
	
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	public Users register(Users user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}
	
	public Map<String, String> verify(Users user) {
	    Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	    );

	    if (authentication.isAuthenticated()) {
	        String accessToken = jwtService.generateAccessToken(user.getUsername());
	        String refreshToken = jwtService.generateRefreshToken(user.getUsername());

	        Map<String, String> tokens = new HashMap<>();
	        tokens.put("accessToken", accessToken);
	        tokens.put("refreshToken", refreshToken);

	        return tokens;
	    } else {
	        throw new RuntimeException("Authentication failed");
	    }
	}


}
