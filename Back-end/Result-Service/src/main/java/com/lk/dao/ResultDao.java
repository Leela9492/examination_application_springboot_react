package com.lk.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lk.entity.ExamResult;

@Repository
public interface ResultDao extends JpaRepository<ExamResult, Long> {
	List<ExamResult> findByUserId(Long userId);

    Optional<ExamResult> findByExamId(Long examId);
}
