package com.gft.desafio_microservice.service_agendamento.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queue.pet-info-request}")
    private String petRequestQueue;

    @Value("${rabbitmq.queue.pet-info-response}")
    private String petResponseQueue;

    @Value("${rabbitmq.queue.appointment-created}")
    private String appointmentCreatedQueue;

    @Value("${rabbitmq.exchange.agendamento-exchange}")
    private String agendamentoExchange;

    @Value("${rabbitmq.routing-key.pet-info-request}")
    private String petInfoRequestRoutingKey;

    @Value("${rabbitmq.routing-key.pet-info-response}")
    private String petInfoResponseRoutingKey;

    @Value("${rabbitmq.routing-key.appointment-created}")
    private String appointmentCreatedRoutingKey;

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

    @Bean
    public Queue petRequestQueue() {
        return new Queue(petRequestQueue, true);
    }

    @Bean
    public Queue petResponseQueue() {
        return new Queue(petResponseQueue, true);
    }

    @Bean
    public Queue appointmentCreatedQueue() {
        return new Queue(appointmentCreatedQueue, true);
    }


    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(agendamentoExchange);
    }

    @Bean
    public Binding petInfoRequest() {
        return BindingBuilder
                .bind(petRequestQueue())
                .to(topicExchange())
                .with(petInfoRequestRoutingKey);
    }

    @Bean
    public Binding petInfoResponse() {
        return BindingBuilder
                .bind(petResponseQueue())
                .to(topicExchange())
                .with(petInfoResponseRoutingKey);
    }

    @Bean
    public Binding appointmentCreated() {
        return BindingBuilder
                .bind(appointmentCreatedQueue())
                .to(topicExchange())
                .with(appointmentCreatedRoutingKey);
    }
}
