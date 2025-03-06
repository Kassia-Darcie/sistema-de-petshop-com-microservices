package com.gft.desafio_microservice.service_cadastro_pets.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gft.desafio_microservice.service_cadastro_pets.exception.PetNotFoundException;
import com.gft.desafio_microservice.service_cadastro_pets.rabbitmq.PetInfoResponseDto;
import com.gft.desafio_microservice.service_cadastro_pets.rabbitmq.PetCreatedPublisher;
import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.gft.desafio_microservice.service_cadastro_pets.client.CatApiClient;
import com.gft.desafio_microservice.service_cadastro_pets.client.DogApiClient;
import com.gft.desafio_microservice.service_cadastro_pets.client.dto.CatApiBreedResponse;
import com.gft.desafio_microservice.service_cadastro_pets.client.dto.DogApiBreedResponse;
import com.gft.desafio_microservice.service_cadastro_pets.dtos.PetDto;
import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;
import com.gft.desafio_microservice.service_cadastro_pets.enuns.Especie;
import com.gft.desafio_microservice.service_cadastro_pets.repository.PetRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PetService {

   private final PetRepository petRepository;
   private final CatApiClient catApiClient;
   private final DogApiClient dogApiClient;
   private final PetCreatedPublisher petCreatedPublisher;
   
   public Pet savePet(PetDto petDto) {
       try {
           var petEntity = new Pet();
           BeanUtils.copyProperties(petDto, petEntity);
           petEntity.setEspecie(Especie.valueOf(petDto.especie().toUpperCase()));
           getAditionalPetData(petEntity);
           Pet createdPet = petRepository.save(petEntity);
           petCreatedPublisher.criarAgendamentoAutomatico(PetInfoResponseDto.fromEntity(createdPet));
           return petEntity;
       } catch (JsonProcessingException e) {
           throw new RuntimeException(e);
       }
   }

   public List<Pet> listAllPets(Specification<Pet> spec) {
      return petRepository.findAll(spec);
   }

   public Pet findPetById(UUID id) {
       return petRepository.findById(id)
               .orElseThrow(() -> new PetNotFoundException(id));
   }

   private void getAditionalPetData(Pet pet) {
      switch (pet.getEspecie()) {
      case CACHORRO:
	 List<DogApiBreedResponse> dogResponse = dogApiClient.buscarRaca(pet
	       .getRaca());
	 if (!dogResponse.isEmpty()) {
	    var breedData = dogResponse.getFirst();
	    pet.setRaca(breedData.name());
	    pet.setImagem(breedData.getImageUrl());
	 }
	 break;
      case GATO:
	 List<CatApiBreedResponse> catResponse = catApiClient.buscarRaca(pet
	       .getRaca());
	 if (!catResponse.isEmpty()) {
	    var breedData = catResponse.getFirst();
	    pet.setRaca(breedData.name());
	    pet.setImagem(breedData.getImageUrl());
	 }
	 break;
      default:
	 throw new IllegalArgumentException("Unexpected value: " + pet
	       .getEspecie());
      }
   }

   public void updatePet(UUID id, PetDto pet) {
      var petToUpdate = this.findPetById(id);
      petToUpdate.setTutor(pet.tutor());
      petToUpdate.setEmailTutor(pet.emailTutor());
      petToUpdate.setIdade(pet.idade());
      petToUpdate.setPeso(pet.peso());
      petToUpdate.setDescricao(pet.descricao());
      petRepository.save(petToUpdate);
   }

   public void deletePet(UUID id) {
      if (!petRepository.existsById(id)) {
          throw new PetNotFoundException(id);
      }
        petRepository.deleteById(id);

   }
}
