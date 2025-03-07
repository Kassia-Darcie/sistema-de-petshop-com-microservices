package com.gft.desafio_microservice.service_cadastro_pets.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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
@Tag(name = "Pets", description = "API para gerenciamento de pets")
public class PetController {

   @Autowired
   private PetService petService;

   @PostMapping
   @Operation(summary = "Cadastrar um novo pet", description = "Cria um novo registro de pet no sistema")
   @ApiResponses({
           @ApiResponse(responseCode = "201", description = "Pet cadastrado com sucesso"),
           @ApiResponse(responseCode = "400", description = "Dados inválidos")
   })
   public ResponseEntity<String> registerPet(@RequestBody @Valid PetDto pet) {
      petService.savePet(pet);

      return ResponseEntity.status(HttpStatus.CREATED).body("Pet cadastrado");
   }

   @GetMapping
   @Operation(
           summary = "Listar todos os pets",
           description = "Retorna uma lista de todos os pets registrados, com opções de filtro",
           parameters = {
                   @Parameter(name = "especie", description = "Filtrar por espécie do pet", examples = {
                           @ExampleObject(name = "cachorro", value = "cachorro"),
                           @ExampleObject(name = "gato", value = "gato"),
                   }),
                   @Parameter(name = "raca", description = "Filtrar por raça do pet")
           }
   )
   @ApiResponse(responseCode = "200", description = "Lista de pets retornada com sucesso")
   public ResponseEntity<List<Pet>> listAllPets(
     @Parameter(required = false, hidden = true)
	 @And({
	       @Spec(path = "especie", params = "especie", spec = EqualIgnoreCase.class),
	       @Spec(path = "raca", params = "raca", spec = LikeIgnoreCase.class)
	 }) Specification<Pet> petSpecification) {
	    return ResponseEntity.ok(petService.listAllPets(petSpecification));
   }

   @GetMapping("/{id}")
   @Operation(summary = "Buscar pet por ID", description = "Retorna um pet específico pelo seu ID")
   @ApiResponses({
           @ApiResponse(responseCode = "200", description = "Pet encontrado"),
           @ApiResponse(responseCode = "404", description = "Pet não encontrado")
   })
   public ResponseEntity<Object> getPetById(@PathVariable("id") UUID petId) {
      Pet pet = petService.findPetById(petId);

      return ResponseEntity.ok(pet);

   }

   @PutMapping("/{id}")
   @Operation(summary = "Atualizar pet", description = "Atualiza os dados de um pet existente")
   @ApiResponses({
           @ApiResponse(responseCode = "200", description = "Pet atualizado com sucesso"),
           @ApiResponse(responseCode = "404", description = "Pet não encontrado"),
           @ApiResponse(responseCode = "400", description = "Dados inválidos")
   })
   public ResponseEntity<String> updatePet(@PathVariable UUID id, @RequestBody @Valid PetDto pet) {
      petService.updatePet(id, pet);

      return ResponseEntity.ok("Pet atualizado");
   }

   @DeleteMapping("/{id}")
   @Operation(summary = "Excluir pet", description = "Remove um pet do sistema")
   @ApiResponses({
           @ApiResponse(responseCode = "204", description = "Pet excluído com sucesso"),
           @ApiResponse(responseCode = "404", description = "Pet não encontrado")
   })
   public ResponseEntity deletePet(@PathVariable UUID id) {
      petService.deletePet(id);
      return ResponseEntity.noContent().build();
   }

}
