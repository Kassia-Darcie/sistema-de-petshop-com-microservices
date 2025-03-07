package com.gft.desafio_microservice.service_cadastro_pets.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record PetDto(

        @Schema(description = "Nome do pet", example = "Rex")
        @NotBlank(message = "O nome do pet é obrigatório")
        @Size(min = 2, max = 100, message = "O nome do pet deve ter entre 2 e 100 caracteres")
        String nome,

        @Schema(description = "Espécie do pet (cachorro ou gato)", example = "cachorro")
        @NotBlank(message = "A espécie do pet é obrigatória")
        @Pattern(regexp = "^(?i)(gato|cachorro)$", message = "Espécie inválida")
        String especie,

        @Schema(description = "Nome do tutor do pet", example = "João Silva")
        @NotBlank(message = "O nome do tutor é obrigatório")
        String tutor,

        @Schema(description = "Email do tutor", example = "joao.silva@email.com")
        @NotBlank
        @Email(message = "Email inválido")
        String emailTutor,

        @Schema(description = "Raça do pet", example = "Labrador")
        @NotBlank(message = "A raça do pet é obrigatória")
        String raca,

        @Schema(description = "Idade do pet em anos ou meses(3 anos)", example = "3 anos")
        @NotBlank @Pattern(regexp = "^(0|[0-9]|10|11) meses$|^([1-9][0-9]*) anos?$", message = "Formato inválido")
        String idade,

        @Schema(description = "Peso do pet em kg", example = "10.5")
        @NotNull(message = "O peso é obrigatório")
        @Positive(message = "O peso deve ser positivo")
        Double peso,

        @Schema(description = "A cor do pet", example = "caramelo")
        @NotNull(message = "A cor é obrigatória")
        String cor,

        @Schema(description = "Descrição do pet", example = "Um cachorro muito amigável e brincalhão")
        @NotBlank
        String descricao) {

}
