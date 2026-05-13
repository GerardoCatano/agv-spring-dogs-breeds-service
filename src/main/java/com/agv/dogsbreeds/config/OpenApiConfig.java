package com.agv.dogsbreeds.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI dogsBreedOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Dog Breeds API")
                        .description("REST API for managing dog breeds — CRUD operations with filtering and search")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("AGV")
                                .email("dev@agv.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
