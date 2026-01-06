package com.lk.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lk.dao.QuestionDao;
import com.lk.entity.Question;
import com.lk.entity.QuestionWrapper;
import com.lk.entity.Response;

@Service
public class QuestionService {
	@Autowired
	private QuestionDao dao;
	
	public List<Question> getAllQuestions(){
		return dao.findAll();
	}
	public String registerQuestion(Question question) {
		dao.save(question);
		return "Sucess";
	}
	public List<Question> getQuestionsByCategory(String category) {
		// TODO Auto-generated method stub
		return dao.findByCategory(category);
	}
	public String registerAll(List<Question> questions) {
		// TODO Auto-generated method stub
		dao.saveAll(questions);
		return "Sucess";
	}
	public List<Integer> getQuestionId(String category, Integer numQuestions) {
		// TODO Auto-generated method stub
		return dao.getRandomNumberQuestionByCategory(category, numQuestions);
	}
	public List<QuestionWrapper> getQuestionsByIds(List<Integer> ids) {
		// TODO Auto-generated method stub
		List<QuestionWrapper> wrappers=new ArrayList<>();
		ids.forEach(id->{
			QuestionWrapper wr=new QuestionWrapper();
			BeanUtils.copyProperties(dao.findById(id).get(), wr);
			wrappers.add(wr);
		});
		return wrappers;
	}
	public Integer calculateScore(List<Response> responses) {
		// TODO Auto-generated method stub
		int score = 0;

	    for (Response res : responses) {

	        if (res.getId() == null || res.getResponse() == null) {
	            continue; // skip invalid response
	        }

	        Question question = dao.findById(res.getId()).orElse(null);

	        if (question == null || question.getRightAnswer() == null) {
	            continue; // skip invalid question
	        }

	        if (question.getRightAnswer().equals(res.getResponse())) {
	            score++;
	        }
	    }

	    return score;
	}
	
	public List<Integer> findQuestionByCategoryAndDifficulty(String category,String difficulty,int limit){
		return dao.findRandomQuestions(category, difficulty, limit);
	}
}
