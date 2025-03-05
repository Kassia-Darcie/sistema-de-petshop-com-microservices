package com.gft.desafio_microservice.service_cadastro_pets.rabbitmq;

import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;
import com.gft.desafio_microservice.service_cadastro_pets.repository.PetRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PetInfoRequestConsumer {

    private final PetRepository petRepository;
    private final PetInfoResponsePublisher petInfoResponsePublisher;

    @RabbitListener(queues = "${rabbitmq.queue.pet-info-request}")
    private void obterDadosPet(UUID petId) {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new EntityNotFoundException("Pet não encontrado"));
        log.info("Enviando dados do pet: {}", pet);
        petInfoResponsePublisher.sendPetInfoResponse(PetInfoResponseDto.fromEntity(pet));
    }
}
