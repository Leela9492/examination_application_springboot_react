package com.lk.entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Exam {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	private String category;
	private String difficulty;
	private Integer totalQuestions;
	@ElementCollection
	private List<Integer> questionIds;
}
