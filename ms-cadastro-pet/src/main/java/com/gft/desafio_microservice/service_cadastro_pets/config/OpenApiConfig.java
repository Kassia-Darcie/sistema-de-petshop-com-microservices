package com.gft.desafio_microservice.service_cadastro_pets.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
//                .servers(List.of(new Server().url("http://localhost:8080")))
                .info(new Info()
                        .title("API para cadastro de pets")
                        .version("1.0")
                        .description("API para cadastro de pets")
                        .contact(new Contact()
                                .name("Kassia Leão")
                                .email("Kassia.Leao@gft.com")));

    }
}
