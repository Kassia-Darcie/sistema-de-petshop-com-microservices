package com.gft.desafio_microservice.service_agendamento.exception;

import jakarta.persistence.EntityNotFoundException;

public class AgendamentoNotFoundException extends EntityNotFoundException {

    public AgendamentoNotFoundException(Long id) {
        super(String.format("Agendamento com id %s não foi encontrado", id));
    }

    public AgendamentoNotFoundException(String message) {
        super(message);
    }
}
