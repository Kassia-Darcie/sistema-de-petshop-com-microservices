package com.gft.desafio_microservice.service_cadastro_pets.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, UUID> {

}
