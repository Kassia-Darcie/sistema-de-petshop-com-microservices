package com.gft.desafio_microservice.service_cadastro_pets.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, UUID>,
      JpaSpecificationExecutor<Pet> {

}
