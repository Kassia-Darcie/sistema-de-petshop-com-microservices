package com.gft.desafio_microservice.service_agendamento.repository;

import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByStatusAndPetId(StatusAgendamento statusAgendamento, String petId);
}
