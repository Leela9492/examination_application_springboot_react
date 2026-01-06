package com.lk.dto;

import lombok.Data;

@Data
public class ResutlRequest {
	private Long examId;
	private Long userId;
	private Integer score;
	private Integer totalQuestions;
}
