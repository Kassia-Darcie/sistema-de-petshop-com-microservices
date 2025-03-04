package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PetCreatedPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final Queue petCreatedQueue;

    public void criarAgendamentoAutomatico(DadosPetParaAgendamento dadosPet) throws JsonProcessingException {
        rabbitTemplate.convertAndSend(petCreatedQueue.getName(), dadosPet.toJson());
    }


}
