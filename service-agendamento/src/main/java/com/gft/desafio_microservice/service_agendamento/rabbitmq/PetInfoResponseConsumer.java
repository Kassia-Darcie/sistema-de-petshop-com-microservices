package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PetInfoResponseConsumer {

    @RabbitListener(queues = "${rabbitmq.queues.pet-info-response}")
    public void receivePetInfoResponse(@Payload String petInfo) {
        log.info(petInfo);
    }
}
