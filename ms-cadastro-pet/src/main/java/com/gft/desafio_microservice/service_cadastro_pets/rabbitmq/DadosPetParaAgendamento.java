package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;

import java.util.UUID;

public record DadosPetParaAgendamento(UUID petId,
                                      String petName,
                                      String especie,
                                      String tutorName,
                                      String tutorEmail,
                                      String raca,
                                      String idade) {

    public static DadosPetParaAgendamento fromEntity(Pet pet) {
        return new DadosPetParaAgendamento(pet.getId(),
                                           pet.getNome(),
                                           pet.getEspecie().toString(),
                                           pet.getTutor(),
                                           pet.getEmailTutor(),
                                           pet.getRaca(),
                                           pet.getIdade());
    }

    public String toJson() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(this);
    }
}
