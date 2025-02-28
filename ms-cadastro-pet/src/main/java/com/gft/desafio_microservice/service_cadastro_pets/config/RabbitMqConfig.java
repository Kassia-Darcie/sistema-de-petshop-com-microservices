package com.gft.desafio_microservice.service_cadastro_pets.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queues.pet-created}")
    private String petCreatedQueueName;

    @Bean
    public Queue petCreatedQueue() {
        return new Queue(petCreatedQueueName, true);
    }
}
