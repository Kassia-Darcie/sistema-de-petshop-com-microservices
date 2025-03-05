package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PetCreatedPublisher {

    @Value("S{rabbitmq.exchange.pet-created-exchange}")
    private String petCreatedExchange;

    @Value("S{rabbitmq.routing-key.pet-created}")
    private String petCreatedRoutingKey;

    private final RabbitTemplate rabbitTemplate;

    public void criarAgendamentoAutomatico(DadosPetParaAgendamento dadosPet) throws JsonProcessingException {
        rabbitTemplate.convertAndSend(petCreatedExchange, petCreatedRoutingKey, dadosPet.toJson());
    }

}
