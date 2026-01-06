package com.lk.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.dto.ExamDto;
import com.lk.dto.ExamRequest;
import com.lk.dto.QuestionWrapper;
import com.lk.dto.Response;
import com.lk.entity.ExamResult;
import com.lk.service.ExamService;

@RestController
@RequestMapping("exam")
public class ExamController {
	
	
	@Autowired
	private ExamService service;
	
	@PostMapping
	public ResponseEntity<List<QuestionWrapper>> createExam(@RequestBody ExamRequest request){
		return new ResponseEntity<>(service.createExam(request),HttpStatus.CREATED);
	}
	
	@PostMapping("/{examId}/submit")
	public ResponseEntity<ExamResult> getScoreByResponse(@PathVariable Long examId,@RequestParam Long userId,@RequestBody List<Response> responses){
		return ResponseEntity.ok(service.checkScoreByResponse(examId,userId,responses));
	}
	
	@GetMapping("getAllExams")
	public ResponseEntity<List<ExamDto>> getAllExams(){
		return ResponseEntity.ok(service.getAllExams());
				
	}
	
	@GetMapping("/{examId}")
	public ResponseEntity<List<QuestionWrapper>> getExamById(@PathVariable Long examId){
		return ResponseEntity.ok(service.findExamById(examId));
	}
}
