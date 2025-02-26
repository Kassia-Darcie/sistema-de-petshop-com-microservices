package com.gft.desafio_microservice.service_cadastro_pets.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PetDto(@NotBlank String nome,
      @NotBlank @Pattern(regexp = "^(?i)(gato|cachorro)$", message = "Espécie inválida") String especie,
      @NotBlank String tutor,
      @NotBlank @Email String emailTutor,
      @NotBlank String raca,
      @NotBlank Integer idade,
      Double peso,
      String cor,
      @NotBlank String descricao) {

}
