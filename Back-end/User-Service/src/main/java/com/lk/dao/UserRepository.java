package com.lk.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lk.entity.UserDetails;

@Repository
public interface UserRepository extends JpaRepository<UserDetails, Long> {
}
