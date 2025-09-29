package com.ecommerce.auth.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.auth.model.Users;
import com.ecommerce.auth.service.JWTService;
import com.ecommerce.auth.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/auth-api")
public class AuthController {
	@Autowired
	private JWTService jwtService;
	@Autowired
	private UserService service;
	@PostMapping("/register")
	public Users registerUser(@RequestBody Users user)
	{
		return service.register(user);
	}
	
	
	@PostMapping("/login")
	public Map<String, String> loginUser(@RequestBody Users user) {
	    return service.verify(user);
	}

	@PostMapping("/refresh-token")
	public Map<String, String> refreshToken(@RequestBody Map<String, String> request) {
	    String refreshToken = request.get("refreshToken");
	    String username = jwtService.extractUserName(refreshToken);

	    if (jwtService.isTokenExpired(refreshToken)) {
	        throw new RuntimeException("Refresh token expired, please login again");
	    }

	    String newAccessToken = jwtService.generateAccessToken(username);

	    Map<String, String> response = new HashMap<>();
	    response.put("accessToken", newAccessToken);
	    response.put("refreshToken", refreshToken); // reuse same refresh token
	    return response;
	}

	@GetMapping("/msg")
	public String greet()
	{
		return "What's up";
	}
    
}
