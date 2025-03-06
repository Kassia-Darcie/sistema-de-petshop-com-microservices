package com.gft.desafio_microservice.service_cadastro_pets.exception;

import jakarta.persistence.EntityNotFoundException;

import java.util.UUID;

public class PetNotFoundException extends EntityNotFoundException {
    public PetNotFoundException(UUID id) {
        super(String.format("Pet com id %s não foi encontrado", id));
    }

    public PetNotFoundException(String message) {
        super(message);
    }

    public PetNotFoundException(String message, Exception cause) {
        super(message, cause);
    }
}
