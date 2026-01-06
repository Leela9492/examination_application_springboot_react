package com.lk.dto;

import lombok.Data;

@Data
public class ExamDto {
	private Long id;
	private String category;
	private String difficulty;
	private Integer totalQuestions;
}
