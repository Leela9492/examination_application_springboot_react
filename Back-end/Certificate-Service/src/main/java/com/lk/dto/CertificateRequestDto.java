package com.lk.dto;

import lombok.Data;

@Data
public class CertificateRequestDto {
	private Long examId;
	private Long userId;
	private String status;
}
