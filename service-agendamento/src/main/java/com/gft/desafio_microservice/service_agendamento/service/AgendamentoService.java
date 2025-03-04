package com.gft.desafio_microservice.service_agendamento.service;

import com.gft.desafio_microservice.service_agendamento.rabbitmq.PetInfoRequestPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AgendamentoService {

    private final PetInfoRequestPublisher petInfoRequestPublisher;

    public void criarAgendamento(String petId) {
        log.info("Criando agendamento para o pet {}", petId);
        petInfoRequestPublisher.sendPetInfoRequest(petId);
    }
}
