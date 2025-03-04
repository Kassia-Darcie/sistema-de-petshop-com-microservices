package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PetInfoRequestPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final TopicExchange topicExchange;

    public void sendPetInfoRequest(String petId) {
        rabbitTemplate.convertAndSend(topicExchange.getName(), "pet.requests", petId);
        log.info("Solicitando dados do pet de id: {}\nExchange: {}\nRoutingKey: {}", petId, topicExchange.getName(), "${rabbitmq.queues.pet-info-request}");
    }
}
