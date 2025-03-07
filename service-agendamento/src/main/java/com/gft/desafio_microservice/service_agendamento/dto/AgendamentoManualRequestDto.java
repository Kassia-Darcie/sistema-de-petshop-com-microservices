package com.gft.desafio_microservice.service_agendamento.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record AgendamentoManualRequestDto(
        @Schema(description = "Data e hora do agendamento", example = "01/01/2022 10:00")
        String data,

        @Schema(description = "Lista de cuidados agendados", example = "[\"banho\", \"tosa\"]")
        String[] cuidados) {


}
