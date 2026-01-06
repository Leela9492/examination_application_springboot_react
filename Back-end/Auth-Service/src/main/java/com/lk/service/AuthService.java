package com.lk.service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lk.client.UserClient;
import com.lk.dao.AuthRepository;
import com.lk.dto.AuthResponse;
import com.lk.dto.LoginRequest;
import com.lk.dto.RegisterRequest;
import com.lk.dto.UserRequestDto;
import com.lk.entity.UserAuth;
import com.lk.util.JwtUtil;

@Service
public class AuthService {
	
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private AuthRepository repository;
	@Autowired
	private JwtUtil jUtil;
	@Autowired
	private UserClient client;
	
	public AuthResponse register(RegisterRequest request) {
		if(repository.findByUsername(request.getUsername()).isPresent()) {
			throw new RuntimeException("user already exists");
		}
		UserAuth auth=new UserAuth();
		auth.setUsername(request.getUsername());
		auth.setPassword(encoder.encode(request.getPassword()));
		auth.setRole("USER");
		UserAuth user=repository.save(auth);
		System.out.println(client.create(user.getId(), new UserRequestDto(
					request.getUsername(),
					request.getEmail(),
					request.getPhone()
				)));
		String token=jUtil.generateToken(user.getUsername(), user.getRole());
		return new AuthResponse(token);
	}
	
	public AuthResponse login(LoginRequest request) {
		System.out.println("AuthService.login()");
		System.out.println(request);
		UserAuth user=repository.findByUsername(request.getUsername()).orElseThrow(()->new RuntimeException("Invalid username or Password"));
		System.out.println(user);
		if(!encoder.matches(request.getPassword(), user.getPassword()))
			throw new RuntimeException("Invalid username or Password");
		return new AuthResponse(jUtil.generateToken(request.getUsername(), user.getRole()));
	}

	public Long getUserIdByToken(String token) {
		// TODO Auto-generated method stub
		String username=jUtil.extractUsername(token);
		UserAuth user=repository.findByUsername(username).orElseThrow(()->new RuntimeException("user not found with username"));
		
		return user.getId();
	}

}
