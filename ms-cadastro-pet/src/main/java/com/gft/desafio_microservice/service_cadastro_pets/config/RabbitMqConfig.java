package com.gft.desafio_microservice.service_cadastro_pets.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter());
        return template;
    }

    @Value("${rabbitmq.queue.pet-created}")
    private String petCreatedQueue;

    @Value("S{rabbitmq.exchange.pet-created-exchange}")
    private String petCreatedExchange;

    @Value("S{rabbitmq.routing-key.pet-created}")
    private String petCreatedRoutingKey;

    @Bean
    public Queue petCreatedQueue() {
        return new Queue(petCreatedQueue, true);
    }

    @Bean
    public DirectExchange petCreatedExchange() {
        return new DirectExchange(petCreatedExchange);
    }

    @Bean
    public Binding petCreatedBinding() {
        return BindingBuilder
                .bind(petCreatedQueue())
                .to(petCreatedExchange())
                .with(petCreatedRoutingKey);
    }

}
