package com.lk.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lk.entity.Certificate;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long>{
	Optional<Certificate> findByUserIdAndExamId(Long userId, Long examId);
}
