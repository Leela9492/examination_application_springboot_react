package com.lk.router;

import java.util.function.Predicate;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

@Component
public class RouterValidator {
	public static final String[] openApiEndpoints= {
			"/auth"
	};
	 public Predicate<ServerHttpRequest> isSecured =
            request -> {
                for (String uri : openApiEndpoints) {
                    if (request.getURI().getPath().contains(uri)) {
                        return false;
                    }
                }
                return true;
            };
}
