package com.gft.desafio_microservice.service_cadastro_pets.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PetDto(@NotBlank String nome,
      @NotBlank @Pattern(regexp = "^(?i)(gato|cachorro)$", message = "Espécie inválida") String especie,
      @NotBlank String tutor,
      @NotBlank @Email String emailTutor,
      @NotBlank String raca,
      @NotBlank @Pattern(regexp = "^(0|[0-9]|10|11) meses$|^([1-9][0-9]*) anos?$", message = "Formato inválido") String idade,
      Double peso,
      String cor,
      @NotBlank String descricao) {

}
