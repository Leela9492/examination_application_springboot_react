package com.lk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CertificateRequestDto {
	private Long examId;
	private Long userId;
	private String status;
}