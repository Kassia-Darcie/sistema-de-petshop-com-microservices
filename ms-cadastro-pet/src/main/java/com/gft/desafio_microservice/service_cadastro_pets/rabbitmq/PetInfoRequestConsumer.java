package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.gft.desafio_microservice.service_cadastro_pets.repository.PetRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PetInfoRequestConsumer {

    private final PetRepository petRepository;
    private final PetInfoResponsePublisher petInfoResponsePublisher;

    @RabbitListener(queues = "${rabbitmq.queues.pet-info-request}")
    private void obterDadosPet(@Payload String petId) {
        var pet = petRepository.findById(UUID.fromString(petId))
                .orElseThrow(() -> new EntityNotFoundException("Pet não encontrado"));
        petInfoResponsePublisher.sendPetInfoResponse(DadosPetParaAgendamento.fromEntity(pet));
    }
}
