package com.lk.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lk.dto.ResultResponse;
import com.lk.dto.ResutlRequest;
import com.lk.service.ResultService;

@RestController
@RequestMapping("result")
public class ResultController {
	@Autowired
	private ResultService service;
	
	@PostMapping("results")
	public ResponseEntity<ResultResponse> getResultResponse(@RequestBody ResutlRequest request){
		return ResponseEntity.ok(service.generateResult(request));
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<ResultResponse>> getResultsByUserId(@PathVariable Long userId){
		return ResponseEntity.ok(service.getExamResultsByUserId(userId));
	}
}
