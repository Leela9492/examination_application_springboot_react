package com.lk.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lk.dto.CertificateRequestDto;
import com.lk.dto.CertificateResponseDto;

@FeignClient("CERTIFICATE-SERVICE")
public interface CertificateClient {
	
	@PostMapping("/certificate")
	public ResponseEntity<CertificateResponseDto> generateCertificate(@RequestBody CertificateRequestDto request);
}
