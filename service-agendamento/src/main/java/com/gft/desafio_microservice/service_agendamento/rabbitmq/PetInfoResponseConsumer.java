package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoEmailDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gft.desafio_microservice.service_agendamento.dto.PetInfoResponseDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.repository.AgendamentoRepository;
import com.gft.desafio_microservice.service_agendamento.repository.PetRepository;

@Service
@AllArgsConstructor
@Slf4j
public class PetInfoResponseConsumer {
    private AgendamentoRepository agendamentoRepository;
    private PetRepository petRepository;
    private AppointmentCreatedPublisher appointmentCreatedPublisher;

    @RabbitListener(queues = "${rabbitmq.queue.pet-info-response}")
    public void receivePetInfoResponse(String petInfo) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            PetInfoResponseDto petInfoResponseDto = objectMapper.readValue(petInfo, PetInfoResponseDto.class);
            List<Agendamento> agendamento = agendamentoRepository.findByStatusAndPetId(StatusAgendamento.PENDENTE, petInfoResponseDto.petId().toString());
            agendamento.forEach((agendamentoPendente) -> {
                if (agendamentoPendente.getPet().getNome() == null) {
                    Pet pet = petRepository.findById(petInfoResponseDto.petId()).get();
                    pet.setNome(petInfoResponseDto.petName());
                    pet.setEspecie(petInfoResponseDto.especie());
                    pet.setTutor(petInfoResponseDto.tutorName());
                    pet.setEmailTutor(petInfoResponseDto.tutorEmail());
                    pet.setRaca(petInfoResponseDto.raca());
                    pet.setIdade(petInfoResponseDto.idade());
                    petRepository.save(pet);
                    agendamentoPendente.setPet(pet);
                    agendamentoPendente.setStatus(StatusAgendamento.AGENDADO);
                    agendamentoRepository.save(agendamentoPendente);

                    appointmentCreatedPublisher.sendAppointmentCreated(AgendamentoEmailDto.fromEntity(agendamentoPendente));
                }
            });

            log.info(agendamento.getFirst().toString());
        } catch (JsonProcessingException e) {
            log.error("Error processing JSON", e);
        }
    }
}
