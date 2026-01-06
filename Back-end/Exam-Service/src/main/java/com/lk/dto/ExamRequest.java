package com.lk.dto;

import lombok.Data;

@Data
public class ExamRequest {
	private String category;
	private String difficulty;
	private Integer totalQuestions;
}
