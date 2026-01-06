package com.lk.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import com.lk.router.RouterValidator;
import com.lk.util.JwtUtil;

@Component
public class JwtAuthenticationFilter
extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

	@Autowired
	private RouterValidator routeValidator;
	@Autowired
	private JwtUtil jwtUtil;
	
	public JwtAuthenticationFilter() {
		super(Config.class);
	}
	
	@Override
	public GatewayFilter apply(Config config) {
	
		return (exchange, chain) -> {
		
		    if (routeValidator.isSecured.test(exchange.getRequest())) {
		
		        if (!exchange.getRequest().getHeaders()
		                .containsKey(HttpHeaders.AUTHORIZATION)) {
		            throw new RuntimeException("Missing Authorization Header");
		        }
		
		        String authHeader =
		                exchange.getRequest()
		                        .getHeaders()
		                        .getFirst(HttpHeaders.AUTHORIZATION);
		
		        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
		            throw new RuntimeException("Invalid Authorization Header");
		        }
		
		        String token = authHeader.substring(7);
		
		        jwtUtil.validateToken(token);
		    }
		
		    return chain.filter(exchange);
		};
	}
	
	public static class Config {}
}
