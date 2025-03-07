package com.gft.desafio_microservice.service_agendamento.dto;

import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.util.DateFormatter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Schema(name = "AgendamentoResponseDto", description = "DTO para resposta de agendamento")
@Data
@Builder
public class AgendamentoResponseDto {

    @Schema(description = "ID do agendamento", example = "1")
    private long id;

    @Schema(description = "Data e hora do agendamento", example = "01/01/2022 às 10:00")
    private String data;

    @Schema(description = "Status do agendamento", example = "AGENDADO")
    private String status;

    @Schema(description = "Informações do pet")
    private PetDto pet;

    @Schema(description = "Lista de cuidados agendados", example = "[\"banho\", \"tosa\"]")
    private List<String> cuidados;

    public static AgendamentoResponseDto fromEntity(Agendamento agendamento) {
        return AgendamentoResponseDto.builder()
                .id(agendamento.getId())
                .data(DateFormatter.convertToString(agendamento.getData()))
                .status(agendamento.getStatus().toString())
                .pet(PetDto.fromEntity(agendamento.getPet()))
                .cuidados(agendamento.getCuidados())
                .build();
    }
}
