package com.lk.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.lk.entity.Question;
@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
	List<Question> findByCategory(String category);

	@Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
	List<Integer> getRandomNumberQuestionByCategory(String category, int numQ);

	@Query(value = """
	        SELECT id FROM question
	        WHERE category = :category AND question_level = :level
	        ORDER BY RAND() LIMIT :limit
	    """, nativeQuery = true)
	List<Integer> findRandomQuestions(String category,String level,int limit);
}
