package org.solace.scholar_ai.api_gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
public class RequestLoggingFilter implements GlobalFilter, Ordered {

	private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		ServerHttpRequest request = exchange.getRequest();
		long startTime = Instant.now().toEpochMilli();
		
		String requestId = request.getId();
		String method = request.getMethod().toString();
		String path = request.getURI().getPath();
		String clientIp = getClientIp(request);

		log.info(">>> Request [{}] {} {} from {}", requestId, method, path, clientIp);

		return chain.filter(exchange).then(Mono.fromRunnable(() -> {
			long duration = Instant.now().toEpochMilli() - startTime;
			int statusCode = exchange.getResponse().getStatusCode() != null 
				? exchange.getResponse().getStatusCode().value() 
				: 0;
			
			log.info("<<< Response [{}] {} {} - Status: {} - {}ms", 
				requestId, method, path, statusCode, duration);
		}));
	}

	private String getClientIp(ServerHttpRequest request) {
		String xForwardedFor = request.getHeaders().getFirst("X-Forwarded-For");
		if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
			return xForwardedFor.split(",")[0].trim();
		}
		
		if (request.getRemoteAddress() != null) {
			return request.getRemoteAddress().getAddress().getHostAddress();
		}
		
		return "unknown";
	}

	@Override
	public int getOrder() {
		return Ordered.HIGHEST_PRECEDENCE;
	}
}
