package com.lk.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.lk.dto.QuestionWrapper;
import com.lk.dto.Response;

@FeignClient("QUESTION-SERVICE")
public interface ExamFeignClient {
	
	@GetMapping("question/random")
	public ResponseEntity<List<Integer>> getRandomQuestions(@RequestParam String category,@RequestParam String difficulty,@RequestParam Integer limit);
	
	@PostMapping("question/getQuestions")
	public ResponseEntity<List<QuestionWrapper>> getQuestionById(@RequestBody List<Integer> ids);
		
	@PostMapping("question/getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}
