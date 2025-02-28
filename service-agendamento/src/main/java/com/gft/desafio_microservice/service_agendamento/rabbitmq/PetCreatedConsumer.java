package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import com.gft.desafio_microservice.service_agendamento.repository.AgendamentoRepository;
import com.gft.desafio_microservice.service_agendamento.repository.PetRepository;
import com.gft.desafio_microservice.service_agendamento.util.AgendamentoFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PetCreatedConsumer {

    private final Queue petCreatedQueue;
    private final PetRepository petRepository;
    private final AgendamentoRepository agendamentoRepository;

    @RabbitListener(queues = "${rabbitmq.queues.pet-created}")
    public void criarAgendamentoAutomatico(@Payload String petCriado) {
        try {
            var mapper = new ObjectMapper();
            Pet pet = mapper.readValue(petCriado, Pet.class);
            Agendamento agendamento = AgendamentoFactory.criarAgendamentoAutomatico(pet);
            agendamentoRepository.save(agendamento);
            log.info(agendamento.toString());
        } catch (Exception e) {
            log.error("Erro ao criar agendamento automatico: {}", e
                    .getMessage());
        }
    }
}
