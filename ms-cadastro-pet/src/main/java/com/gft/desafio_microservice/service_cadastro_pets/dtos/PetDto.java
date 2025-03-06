package com.gft.desafio_microservice.service_cadastro_pets.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;

public record PetDto(

        @NotBlank(message = "O nome do pet é obrigatório")
        @Size(min = 2, max = 100, message = "O nome do pet deve ter entre 2 e 100 caracteres")
        String nome,
        @NotBlank(message = "A espécie do pet é obrigatória")
        @Pattern(regexp = "^(?i)(gato|cachorro)$", message = "Espécie inválida")
        String especie,
        @NotBlank(message = "O nome do tutor é obrigatório")
        String tutor,
        @NotBlank
        @Email(message = "Email inválido")
        String emailTutor,
        @NotBlank(message = "A raça do pet é obrigatória")
        String raca,
        @NotBlank @Pattern(regexp = "^(0|[0-9]|10|11) meses$|^([1-9][0-9]*) anos?$", message = "Formato inválido")
        String idade,
        Double peso,
        String cor,
        @NotBlank
        String descricao) {

}
