package com.lk.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lk.entity.UserAuth;

@Repository
public interface AuthRepository extends JpaRepository<UserAuth, Long>{
	Optional<UserAuth> findByUsername(String username);
}
