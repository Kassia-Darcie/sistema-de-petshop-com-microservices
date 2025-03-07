package com.gft.desafio_microservice.service_cadastro_pets.exception;

import java.time.LocalDateTime;

public record ErrorResponse(int status, String message, LocalDateTime timestamp) {
}
