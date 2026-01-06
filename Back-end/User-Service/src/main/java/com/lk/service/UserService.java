package com.lk.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lk.dao.UserRepository;
import com.lk.dto.UserRequestDto;
import com.lk.dto.UserResponseDto;
import com.lk.entity.UserDetails;

@Service
public class UserService {
	@Autowired
	private UserRepository repo;
	public UserResponseDto registerUser(Long userId,UserRequestDto request) {
		UserDetails details=new UserDetails();
		BeanUtils.copyProperties(request, details);
		details.setId(userId);
		UserDetails savedDetails=repo.save(details);
		UserResponseDto response=new UserResponseDto();
		BeanUtils.copyProperties(savedDetails, response);
		return response;
	}
	public UserResponseDto getUserById(Long userId) {
		// TODO Auto-generated method stub
		UserDetails details=repo.findById(userId).orElseThrow(()->new RuntimeException("user not found with userId:: "+userId));
		UserResponseDto response=new UserResponseDto();
		BeanUtils.copyProperties(details, response);
		return response;
	}
}
