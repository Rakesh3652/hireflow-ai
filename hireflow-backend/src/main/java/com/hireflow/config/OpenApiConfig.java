package com.hireflow.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI metadata shown in Swagger UI.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI hireflowOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("HireFlow AI API")
                        .version("v1")
                        .description("AI-powered hiring platform: jobs, candidates, pipeline and AI matching."));
    }
}