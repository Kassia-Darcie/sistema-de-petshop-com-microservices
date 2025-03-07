package com.gft.desafio_microservice.service_agendamento.service;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoEmailDto;
import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoManualRequestDto;
import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoResponseDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.exception.AgendamentoNotFoundException;
import com.gft.desafio_microservice.service_agendamento.rabbitmq.AppointmentCreatedPublisher;
import com.gft.desafio_microservice.service_agendamento.rabbitmq.PetInfoRequestPublisher;
import com.gft.desafio_microservice.service_agendamento.repository.AgendamentoRepository;
import com.gft.desafio_microservice.service_agendamento.repository.PetRepository;
import com.gft.desafio_microservice.service_agendamento.util.AgendamentoFactory;
import com.gft.desafio_microservice.service_agendamento.util.DateFormatter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AgendamentoService {

    private final PetInfoRequestPublisher petInfoRequestPublisher;
    private final AppointmentCreatedPublisher appointmentCreatedPublisher;
    private final PetRepository petRepository;
    private final AgendamentoRepository agendamentoRepository;

    public StatusAgendamento criarAgendamento(String petId, AgendamentoManualRequestDto agendamentoManualRequestDto) {
        Optional<Pet> petArmazenado = petRepository.findById(petId);
        Pet pet = new Pet();
        pet.setId(petId);
        Agendamento agendamento = AgendamentoFactory.criarAgendamentoManual(agendamentoManualRequestDto, pet);
        if (petArmazenado.isPresent()) {
            agendamento = AgendamentoFactory.criarAgendamentoManual(agendamentoManualRequestDto, petArmazenado.get());
            agendamento.setStatus(StatusAgendamento.AGENDADO);
            log.info("Pet encontrado: {}", pet);
        } else {
            log.info("Solicitando dados do pet {}", petId);
            petInfoRequestPublisher.sendPetInfoRequest(UUID.fromString(petId));
        }

        var novoAgendamento = agendamentoRepository.save(agendamento);
        appointmentCreatedPublisher.sendAppointmentCreated(AgendamentoEmailDto.fromEntity(novoAgendamento));
        log.info("Criando agendamento para o pet {}", petId);

        return agendamento.getStatus();
    }

    public List<AgendamentoResponseDto> listarAgendamentos() {

        return agendamentoRepository.findAll().stream()
                .map(AgendamentoResponseDto::fromEntity)
                .toList();
    }

    public Agendamento obterAgendamento(Long agendamentoId) {
        return agendamentoRepository.findById(agendamentoId)
                .orElseThrow(() -> new AgendamentoNotFoundException(agendamentoId));
    }

    public void atualizarHorarioAgendamento(Long id, String novoHorario) {
        Agendamento agendamento = obterAgendamento(id);
        agendamento.setData(DateFormatter.convertToLocalDateTime(novoHorario));
        agendamento.setStatus(StatusAgendamento.AGENDADO);
        agendamentoRepository.save(agendamento);
        log.info("Horário do agendamento {} atualizado para {}", id, novoHorario);
    }

    public void cancelarAgendamento(Long agendamentoId) {
        Agendamento agendamento = obterAgendamento(agendamentoId);
        agendamento.setStatus(StatusAgendamento.CANCELADO);
        agendamentoRepository.save(agendamento);
        log.info("Agendamento {} cancelado", agendamentoId);
    }

    public void deletarAgendamento(Long agendamentoId) {
        if (!agendamentoRepository.existsById(agendamentoId)) {
            throw new AgendamentoNotFoundException(agendamentoId);
        }

        agendamentoRepository.deleteById(agendamentoId);
        log.info("Agendamento {} deletado", agendamentoId);
    }
}
