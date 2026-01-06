package com.lk.dto;

import lombok.Data;

@Data
public class ExamSubmissionResponse {
	private Long examId;
	private Long userId;
	private Integer score;
	private Integer totalQuestions;
	private String status;
}
