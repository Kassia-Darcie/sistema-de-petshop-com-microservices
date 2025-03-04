package com.gft.desafio_microservice.service_agendamento.controller;

import com.gft.desafio_microservice.service_agendamento.rabbitmq.PetInfoRequestPublisher;
import com.gft.desafio_microservice.service_agendamento.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/agendamento")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping(params = "petId")
    public void criarAgendamento(@RequestParam("petId") String petId) {
        agendamentoService.criarAgendamento(petId);
    }
}
