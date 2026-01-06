package com.lk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class UserDetails {
	@Id
	private Long id;
	private String name;
	private String email;
	private String phone; 
	private String role;
}
