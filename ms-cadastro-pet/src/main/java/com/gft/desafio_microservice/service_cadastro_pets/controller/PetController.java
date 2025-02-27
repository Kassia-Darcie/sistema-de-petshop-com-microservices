package com.gft.desafio_microservice.service_cadastro_pets.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gft.desafio_microservice.service_cadastro_pets.dtos.PetDto;
import com.gft.desafio_microservice.service_cadastro_pets.entity.Pet;
import com.gft.desafio_microservice.service_cadastro_pets.service.PetService;

import jakarta.validation.Valid;
import net.kaczmarzyk.spring.data.jpa.domain.EqualIgnoreCase;
import net.kaczmarzyk.spring.data.jpa.domain.LikeIgnoreCase;
import net.kaczmarzyk.spring.data.jpa.web.annotation.And;
import net.kaczmarzyk.spring.data.jpa.web.annotation.Spec;


@RestController
@RequestMapping("/api/pets")
public class PetController {

   @Autowired
   private PetService petService;

   @PostMapping
   public ResponseEntity<String> registerPet(@RequestBody @Valid PetDto pet) {
      petService.savePet(pet);

      return ResponseEntity.status(HttpStatus.CREATED).body("Pet cadastrado");
   }

   @GetMapping
   public ResponseEntity<List<Pet>> listAllPets(
	 @And({
	       @Spec(path = "especie", params = "especie", spec = EqualIgnoreCase.class),
	       @Spec(path = "raca", params = "raca", spec = LikeIgnoreCase.class)
	 }) Specification<Pet> petSpecification
	 ) {
	    return ResponseEntity.ok(petService.listAllPets(petSpecification));
   }

   @GetMapping("/{id}")
   public ResponseEntity<Object> getPetById(@PathVariable("id") UUID petId) {
      Optional<Pet> pet = petService.findPetById(petId);
      if (pet.isEmpty()) {
	 return ResponseEntity.status(HttpStatus.NOT_FOUND)
	       .body("Pet não encontrado.");
      } 
      return ResponseEntity.ok(pet.get());

   }

   @PutMapping("/{id}")
   public ResponseEntity<String> updatePet(@PathVariable UUID id,
	 @RequestBody PetDto pet) {
      if (petService.findPetById(id).isEmpty()) {
	 return ResponseEntity.status(HttpStatus.NOT_FOUND)
	       .body("Pet não encontrado.");
      }

      petService.updatePet(id, pet);

      return ResponseEntity.ok("Pet atualizado");
   }

   @DeleteMapping("/{id}")
   public ResponseEntity deletePet(@PathVariable UUID id) {
      // TODO exception handling
      petService.deletePet(id);
      return ResponseEntity.noContent().build();
   }

}
