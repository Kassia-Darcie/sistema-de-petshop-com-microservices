package com.gft.desafio_microservice.service_agendamento.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Agendamento de cuidados para Pets")
                        .version("1.0")
                        .description("API para gerenciamento de agendamentos de cuidados para pets")
                        .contact(new Contact()
                                .name("Kassia Leão")
                                .email("Kassia.Leao@gft.com")));

    }
}
