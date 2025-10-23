package org.solace.scholar_ai.api_gateway.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import jakarta.annotation.PostConstruct;
import org.springdoc.core.properties.AbstractSwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashSet;
import java.util.Set;

/**
 * Swagger configuration for the API Gateway.
 * 
 * This pulls together API docs from all our microservices into one place,
 * making it easier to browse and test all endpoints.
 */
@Configuration
public class SwaggerConfig {
    private final SwaggerUiConfigProperties swaggerUiConfigProperties;

    public SwaggerConfig(SwaggerUiConfigProperties swaggerUiConfigProperties) {
        this.swaggerUiConfigProperties = swaggerUiConfigProperties;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ScholarAI API Gateway")
                        .description("API Gateway for ScholarAI - aggregates all our microservices")
                        .version("1.0")
                        .contact(new Contact()
                                .name("ScholarAI Dev Team")
                                .email("dev@scholarai.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }

    /**
     * Wire up the Swagger docs from our downstream services.
     * TODO: add project service when it's ready
     */
    @PostConstruct
    public void init() {
        Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> urls = new HashSet<>();

        // User management APIs
        urls.add(new AbstractSwaggerUiConfigProperties.SwaggerUrl(
                "User Service API",
                "/user-service/v3/api-docs",
                null));

        // Email & notification APIs
        urls.add(new AbstractSwaggerUiConfigProperties.SwaggerUrl(
                "Notification Service API",
                "/notification-service/v3/api-docs",
                null));

        swaggerUiConfigProperties.setUrls(urls);
    }
}
