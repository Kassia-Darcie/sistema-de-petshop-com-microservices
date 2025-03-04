package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PetInfoResponsePublisher {
    private final RabbitTemplate rabbitTemplate;

    public void sendPetInfoResponse(DadosPetParaAgendamento dadosPet) {
        try {
            rabbitTemplate.convertAndSend("pet.responses", dadosPet.toJson());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
