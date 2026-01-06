package com.lk.util;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String SECRET="";
	
	public void validateToken(final String token) {
        Jwts.parser()
        	.verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
        	.build()
        	.parseSignedClaims(token);
    }

    public Claims getClaims(String token) {
        return Jwts.parser()
        		.verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
        		.build()
        		.parseSignedClaims(token)
        		.getPayload();
    }
}
