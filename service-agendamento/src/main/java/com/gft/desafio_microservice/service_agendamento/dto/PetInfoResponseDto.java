package com.gft.desafio_microservice.service_agendamento.dto;

import java.util.UUID;

public record PetInfoResponseDto(String petId,
                               String petName,
                               String especie,
                               String tutorName,
                               String tutorEmail,
                               String raca,
                               String idade) {

}
