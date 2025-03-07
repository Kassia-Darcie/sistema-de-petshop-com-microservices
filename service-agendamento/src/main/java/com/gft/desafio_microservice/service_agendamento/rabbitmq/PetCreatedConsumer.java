package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoEmailDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import com.gft.desafio_microservice.service_agendamento.repository.AgendamentoRepository;
import com.gft.desafio_microservice.service_agendamento.util.AgendamentoFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PetCreatedConsumer {

    private final AgendamentoRepository agendamentoRepository;
    private final AppointmentCreatedPublisher appointmentCreatedPublisher;

    @RabbitListener(queues = "${rabbitmq.queue.pet-created}")
    public void criarAgendamentoAutomatico(@Payload String petCriado) {
        try {
            var mapper = new ObjectMapper();
            Pet pet = mapper.readValue(petCriado, Pet.class);
            Agendamento agendamento = AgendamentoFactory.criarAgendamentoAutomatico(pet);
            agendamento = agendamentoRepository.save(agendamento);
            log.info(agendamento.toString());

            appointmentCreatedPublisher.sendAppointmentCreated(AgendamentoEmailDto.fromEntity(agendamento));
        } catch (Exception e) {
            log.error("Erro ao criar agendamento automatico: {}", e
                    .getMessage());
        }
    }
}
