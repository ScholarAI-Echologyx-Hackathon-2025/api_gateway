package org.solace.scholar_ai.api_gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ApiGatewayApplication {

	private static final Logger log = LoggerFactory.getLogger(ApiGatewayApplication.class);

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ApiGatewayApplication.class, args);
		Environment env = context.getEnvironment();
		
		String port = env.getProperty("server.port", "8989");
		String profile = env.getProperty("spring.profiles.active", "default");
		
		log.info("\n----------------------------------------------------------\n\t" +
				"API Gateway is running!\n\t" +
				"Profile(s): \t{}\n\t" +
				"Gateway: \thttp://localhost:{}\n\t" +
				"Swagger: \thttp://localhost:{}/swagger-ui.html\n" +
				"----------------------------------------------------------",
				profile, port, port);
	}
}
