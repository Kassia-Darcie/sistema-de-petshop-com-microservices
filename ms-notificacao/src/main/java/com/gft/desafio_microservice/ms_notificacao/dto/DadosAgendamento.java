package com.gft.desafio_microservice.ms_notificacao.dto;

import java.util.List;

public record DadosAgendamento(
        Long id,
        String nomePet,
        String nomeTutor,
        String emailTutor,
        String dataAgendamento,
        String horarioAgendamento,
        List<String> cuidados,
        String status
) {
}
