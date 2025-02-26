package com.gft.desafio_microservice.service_cadastro_pets.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gft.desafio_microservice.service_cadastro_pets.dtos.PetDto;
import com.gft.desafio_microservice.service_cadastro_pets.service.PetService;

@RestController
@RequestMapping("/api/pets")
public class PetController {

   @Autowired
   private PetService petService;

   @PostMapping
   public ResponseEntity<String> registerPet(@RequestBody PetDto pet) {
      petService.savePet(pet);

      return ResponseEntity.status(HttpStatus.CREATED).body("Pet cadastrado");
   }

}
