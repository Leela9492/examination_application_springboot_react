package com.lk.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lk.client.ExamFeignClient;
import com.lk.client.ResultClient;
import com.lk.dao.ExamRepository;
import com.lk.dto.ExamDto;
import com.lk.dto.ExamRequest;
import com.lk.dto.QuestionWrapper;
import com.lk.dto.Response;
import com.lk.dto.ResultRequestDto;
import com.lk.dto.ResultResponseDto;
import com.lk.entity.Exam;
import com.lk.entity.ExamResult;

@Service
public class ExamService {
	
	
	@Autowired
	private ExamRepository repo;
	@Autowired
	private ExamFeignClient client;
	@Autowired
	private ResultClient resultClient;
	public List<QuestionWrapper> createExam(ExamRequest request){
		// TODO create exam using client and store exam details in database
		List<Integer> questions=client.getRandomQuestions(request.getCategory(), request.getDifficulty(), request.getTotalQuestions()).getBody();
		Exam exam=new Exam();
		exam.setCategory(request.getCategory());
		exam.setDifficulty(request.getDifficulty());
		exam.setQuestionIds(questions);
		repo.save(exam);
		return getQuestionsByIds(questions);
	}
	private List<QuestionWrapper> getQuestionsByIds(List<Integer> ids) {
		// TODO generate questions using id's
		return client.getQuestionById(ids).getBody();
	}
	
	public ExamResult checkScoreByResponse(Long examId,Long userId,List<Response> responses) {
		// TODO generate result and store it in database using examresult class
		int score=client.getScore(responses).getBody();
		ResultRequestDto rrd=new ResultRequestDto();
		rrd.setExamId(examId);
		rrd.setUserId(userId);
		rrd.setScore(score);
		rrd.setTotalQuestions(responses.size());
		ResultResponseDto response=resultClient.getResultResponse(rrd).getBody();
		
		ExamResult result=new ExamResult();
		result.setExamId(examId);
		result.setUserId(userId);
		result.setScore(score);
		result.setTotalQuestions(response.getTotalQuestions());
		result.setStatus(response.getStatus());
		return result;
	}
	public List<ExamDto> getAllExams() {
		// TODO Auto-generated method stub
		List<ExamDto> examDtos=new ArrayList<>();
		List<Exam> exams=repo.findAll();
		exams.forEach(exam->{
			ExamDto dto=new ExamDto();
			BeanUtils.copyProperties(exam, dto);
			dto.setTotalQuestions(exam.getQuestionIds().size());
			examDtos.add(dto);
		});
		return examDtos;
	}
	public List<QuestionWrapper> findExamById(Long id) {
		// TODO Auto-generated method stub
		Exam exam=repo.findById(id).orElseThrow(()->new RuntimeException("exam not found with id:: "+id));
		
		return client.getQuestionById(exam.getQuestionIds()).getBody();
	}
}
