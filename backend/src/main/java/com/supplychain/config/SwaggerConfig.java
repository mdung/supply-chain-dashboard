package com.supplychain.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Supply Chain Management API")
                        .version("1.0.0")
                        .description("API documentation for Supply Chain Management Dashboard")
                        .contact(new Contact()
                                .name("Supply Chain Team")
                                .email("support@supplychain.com")));
    }
}

