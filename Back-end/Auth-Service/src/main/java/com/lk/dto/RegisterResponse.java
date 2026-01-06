package com.lk.dto;

import lombok.Data;

@Data
public class RegisterResponse {
	private Integer id;
	private String name;
	private String email;
	private String phone;
}