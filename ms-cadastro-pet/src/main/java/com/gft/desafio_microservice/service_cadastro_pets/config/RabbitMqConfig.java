package com.gft.desafio_microservice.service_cadastro_pets.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Bean
    public Queue petCreatedQueue() {
        return new Queue("pet_created", true);
    }
}
