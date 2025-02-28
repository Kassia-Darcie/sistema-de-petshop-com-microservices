package com.gft.desafio_microservice.service_agendamento.repository;

import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, String> {
}
