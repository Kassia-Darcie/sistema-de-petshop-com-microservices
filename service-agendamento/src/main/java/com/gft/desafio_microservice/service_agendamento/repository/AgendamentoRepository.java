package com.gft.desafio_microservice.service_agendamento.repository;

import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
