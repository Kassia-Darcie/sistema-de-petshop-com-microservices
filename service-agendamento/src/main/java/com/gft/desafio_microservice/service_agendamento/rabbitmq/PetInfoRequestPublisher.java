package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PetInfoRequestPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.agendamento-exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key.pet-info-request}")
    private String routingKey;

    public void sendPetInfoRequest(UUID petId) {
        
        rabbitTemplate.convertAndSend(exchange, routingKey, petId);
        log.info("Solicitando dados do pet de id: {}\nExchange: {}\nRoutingKey: {}", petId, exchange, routingKey);
    }
}
