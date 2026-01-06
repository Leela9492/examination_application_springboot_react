package com.lk.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lk.dao.CertificateRepository;
import com.lk.dto.CertificateRequestDto;
import com.lk.dto.CertificateResponseDto;
import com.lk.entity.Certificate;

@Service
public class CertificateService {

	@Autowired
	private CertificateRepository repo;
	
	public CertificateResponseDto generate(CertificateRequestDto request) {
		// TODO Auto-generated method stub
		if(!request.getStatus().equalsIgnoreCase("pass"))
			throw new RuntimeException("Certificate not generated for failed candidates");
		repo.findByUserIdAndExamId(request.getUserId(), request.getExamId()).ifPresent((c)->{
			throw new RuntimeException("Certificate already exists");
		});
		Certificate ctf=new Certificate();
		ctf.setExamId(request.getExamId());
		ctf.setUserId(request.getUserId());
		ctf.setIssuedAt(LocalDateTime.now());
		ctf.setCertificateNumber("CERT- "+UUID.randomUUID());
		ctf.setCertificateUrl("http://certificate.myapp.com/"+UUID.randomUUID());
		CertificateResponseDto response=new CertificateResponseDto();
		BeanUtils.copyProperties(ctf, response);
		
		Certificate savedCertificate=repo.save(ctf);
		response.setCertificateId("CERT"+savedCertificate.getId());
		return response;
	}
	
}
