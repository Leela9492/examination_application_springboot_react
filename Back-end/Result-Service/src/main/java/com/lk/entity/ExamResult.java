package com.lk.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ExamResult {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long examId;
	private Long userId;
	private Integer score;
	private Integer totalQuestions;
	private Double percentage;
	private String status;
	private LocalDateTime submittedAt;
}
