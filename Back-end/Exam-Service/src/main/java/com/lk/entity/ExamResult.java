package com.lk.entity;

import lombok.Data;

@Data
public class ExamResult {
	private Long userId;
	private Long examId;
	private Integer score;
	private Integer totalQuestions;
	private String status;
}
