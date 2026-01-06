package com.lk.rest;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lk.dto.AuthResponse;
import com.lk.dto.LoginRequest;
import com.lk.dto.RegisterRequest;
import com.lk.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private AuthService service;
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request){
		System.out.println("AuthController.register()");
		return new ResponseEntity<>(service.register(request),HttpStatus.CREATED);
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
		return ResponseEntity.ok(service.login(request));
	}
	
	@PostMapping("/userId")
	public ResponseEntity<Long> getUserId(@RequestBody Map<String,String> body){
		String token=body.get("token");
		return ResponseEntity.ok(service.getUserIdByToken(token));
	}
	
}
