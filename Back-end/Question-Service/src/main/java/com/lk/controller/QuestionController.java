package com.lk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.entity.Question;
import com.lk.entity.QuestionWrapper;
import com.lk.entity.Response;
import com.lk.service.QuestionService;

@RestController
@RequestMapping("question")
@CrossOrigin(origins="http://localhost:3000")
public class QuestionController {

	@Autowired
	private QuestionService service;
	@GetMapping("allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		return new ResponseEntity<>(service.getAllQuestions(),HttpStatus.OK);
	}
	@PostMapping("add")
	public ResponseEntity<String> registerQuestion(@RequestBody Question question) {
		return new ResponseEntity<>(service.registerQuestion(question),HttpStatus.OK); 
	}
	@GetMapping("category/{category}")
	public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category){
		return new ResponseEntity<>(service.getQuestionsByCategory(category),HttpStatus.OK);
	}
	@PostMapping("addAll")
	public ResponseEntity<String> registerQuestions(@RequestBody List<Question> questions){
		return new ResponseEntity<>(service.registerAll(questions),HttpStatus.OK);
	}
	//generate list of id's of questions
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> getQuestionNumbers(@RequestParam String category, @RequestParam Integer numQuestions){
		return new ResponseEntity<>(service.getQuestionId(category,numQuestions),HttpStatus.OK);
	}
	//getQuestions using list of integer id's
	
	@PostMapping("getQuestions")
	public ResponseEntity<List<QuestionWrapper>> getQuestionById(@RequestBody List<Integer> ids){
		return new ResponseEntity<>(service.getQuestionsByIds(ids),HttpStatus.OK);
	}
	
	//calculate score using response object
	@PostMapping("getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
		return new ResponseEntity<>(service.calculateScore(responses),HttpStatus.OK);
	}
	@GetMapping("random")
	public ResponseEntity<List<Integer>> getRandomQuestions(@RequestParam String category,@RequestParam String difficulty,@RequestParam Integer limit){
		return new ResponseEntity<>(service.findQuestionByCategoryAndDifficulty(category, difficulty, limit),HttpStatus.OK);
	}
}
