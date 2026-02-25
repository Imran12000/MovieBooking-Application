package com.movieBooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieBooking.DTO.RagisterDTO;
import com.movieBooking.entities.Users;
import com.movieBooking.services.AuthenticationServices;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationServices authentiocationservices;
	
	@PostMapping("/ragistrenormalUser")
	public ResponseEntity<Users> ragisterNormalUser(@RequestBody RagisterDTO ragisterdto){
		
		return ResponseEntity.ok(authentiocationservices.ragisterAdminUser(ragisterdto));
	}
}
