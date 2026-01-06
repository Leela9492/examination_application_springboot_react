package com.lk.util;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private final String SECRET="kF9#qL2!XvP@8JmZs6T^aR4WcYdHnB3Ew0uUo%M5C$G";
	
	
	public String generateToken(String username,String role) {
		return Jwts.builder()
				.subject(username)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
				.compact();
	}
	public String extractUsername(String token) {
		return Jwts.parser()
				.verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
	}
}
