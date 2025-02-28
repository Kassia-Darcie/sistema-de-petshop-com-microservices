package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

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
}
