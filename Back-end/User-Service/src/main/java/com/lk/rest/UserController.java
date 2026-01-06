package com.lk.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lk.dto.UserRequestDto;
import com.lk.dto.UserResponseDto;
import com.lk.service.UserService;

@RestController
@RequestMapping("users")
public class UserController {
	@Autowired
	private UserService service;
	@PostMapping("{userId}")
	public ResponseEntity<UserResponseDto> create(@PathVariable Long userId,@RequestBody UserRequestDto request){
		return new ResponseEntity<>(service.registerUser(userId,request),HttpStatus.CREATED);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserResponseDto> getUser(@PathVariable Long userId){
		return new ResponseEntity<>(service.getUserById(userId),HttpStatus.OK);
	}
}
