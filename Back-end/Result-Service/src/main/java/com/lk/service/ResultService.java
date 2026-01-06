package com.lk.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lk.client.CertificateClient;
import com.lk.dao.ResultDao;
import com.lk.dto.CertificateRequestDto;
import com.lk.dto.ResultResponse;
import com.lk.dto.ResutlRequest;
import com.lk.entity.ExamResult;

@Service
public class ResultService {
	@Autowired
	private ResultDao dao;
	@Autowired
	private CertificateClient client;
	public ResultResponse generateResult(ResutlRequest request) {
		// TODO Auto-generated method stub
		ExamResult result=new ExamResult();
		BeanUtils.copyProperties(request, result);
		result.setPercentage(((result.getScore()*100.0)/result.getTotalQuestions()));
		result.setStatus(result.getPercentage()>=40?"PASS":"FAIL");
		result.setSubmittedAt(LocalDateTime.now());
		ExamResult savedResult=dao.save(result);
		if(savedResult.getStatus().equalsIgnoreCase("PASS"))
			System.out.println(client.generateCertificate(new CertificateRequestDto(
					savedResult.getExamId(),
					savedResult.getUserId(),
					savedResult.getStatus()
					)));
		ResultResponse response=new ResultResponse();
		BeanUtils.copyProperties(savedResult, response);
		return response;
	}
	public List<ResultResponse> getExamResultsByUserId(Long userId) {
		// TODO Auto-generated method stub
		List<ResultResponse> responses=new ArrayList<>();
		List<ExamResult> results=dao.findByUserId(userId);
		results.forEach(result->{
			ResultResponse response=new ResultResponse();
			BeanUtils.copyProperties(result, response);
			responses.add(response);
		});
		return responses;
	}
	

}
