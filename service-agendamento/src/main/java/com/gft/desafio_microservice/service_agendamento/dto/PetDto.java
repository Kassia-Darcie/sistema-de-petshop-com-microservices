package com.gft.desafio_microservice.service_agendamento.dto;

import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record PetDto(
    @Schema(example = "Rex")
    String petName,

    @Schema(example = "cachorro")
    String especie,

    @Schema(example = "Fulano de Tal")
    String tutorName,

    @Schema(example = "fulano@email.com")
    String tutorEmail,

    @Schema(example = "Labrador")
    String raca,

    @Schema(example = "3 anos", implementation = String.class)
    String idade) {

    public static PetDto fromEntity(Pet pet) {
        return PetDto.builder()
                .petName(pet.getNome())
                .especie(pet.getEspecie())
                .tutorName(pet.getTutor())
                .tutorEmail(pet.getEmailTutor())
                .raca(pet.getRaca())
                .idade(pet.getIdade())
                .build();
    }
}
