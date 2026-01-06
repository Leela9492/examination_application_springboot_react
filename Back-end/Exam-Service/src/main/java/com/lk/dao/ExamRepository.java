package com.lk.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lk.entity.Exam;


@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

}
