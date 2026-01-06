package com.lk.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lk.dto.RegisterResponse;
import com.lk.dto.UserRequestDto;


@FeignClient("USER-SERVICE")
public interface UserClient {
	
	@PostMapping("/users/{userId}")
	public ResponseEntity<RegisterResponse> create(@PathVariable Long userId,@RequestBody UserRequestDto request);
}
