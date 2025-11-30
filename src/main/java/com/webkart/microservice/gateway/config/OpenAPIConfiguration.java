package com.webkart.microservice.gateway.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfiguration {
    @Bean
    public OpenAPI gatewayOpenAPI() {
        return new OpenAPI().info(new Info().title("Gateway Service")
                .description("Gateway service to access all micro-service applications of Webkart")
                .version("1.0")
                .license(new License().name("Apache 2.0")));
    }
}
