package com.lk.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lk.dto.ResultRequestDto;
import com.lk.dto.ResultResponseDto;

@FeignClient("RESULT-SERVICE")
public interface ResultClient {
	
	@PostMapping("/result/results")
	public ResponseEntity<ResultResponseDto> getResultResponse(@RequestBody ResultRequestDto request);
}
