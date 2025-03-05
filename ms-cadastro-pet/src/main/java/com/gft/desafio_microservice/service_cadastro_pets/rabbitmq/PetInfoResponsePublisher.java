package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PetInfoResponsePublisher {
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.routing-key.pet-info-response}")
    private String petInfoResponseRoutingKey;

    public void sendPetInfoResponse(DadosPetParaAgendamento dadosPet) {
        try {
            rabbitTemplate.convertAndSend(petInfoResponseRoutingKey, dadosPet.toJson());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
