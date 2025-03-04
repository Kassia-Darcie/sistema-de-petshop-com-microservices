package com.gft.desafio_microservice.service_agendamento.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queues.pet-info-request}")
    private String petRequest;

    @Value("${rabbitmq.queues.pet-info-response}")
    private String petResponse;

    @Bean
    public Queue petRequestQueue() {
        return new Queue(petRequest, true);
    }

    @Bean
    public Queue petResponseQueue() {
        return new Queue(petResponse, true);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange("pet-info-exchange");
    }

    @Bean
    public Binding petInfoRequest() {
        return BindingBuilder
                .bind(petRequestQueue())
                .to(topicExchange())
                .with(petRequest);
    }

    @Bean
    public Binding petInfoResponse() {
        return BindingBuilder
                .bind(petResponseQueue())
                .to(topicExchange())
                .with(petResponse);
    }
}
