package com.lk.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lk.dto.CertificateRequestDto;
import com.lk.dto.CertificateResponseDto;
import com.lk.service.CertificateService;

@RestController
@RequestMapping("certificate")
public class CertificateController {
	
	@Autowired
	private CertificateService service;
	
	@PostMapping
	public ResponseEntity<CertificateResponseDto> generateCertificate(@RequestBody CertificateRequestDto request){
		return new ResponseEntity<>(service.generate(request),HttpStatus.CREATED);
	}
}
