package com.gft.desafio_microservice.service_agendamento.controller;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoManualRequestDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/agendamento")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @GetMapping
    public ResponseEntity<List<Agendamento>> listarAgendamentos() {
        return ResponseEntity.ok(agendamentoService.listarAgendamentos());
    }
    

    @PostMapping(params = "petId")
    public ResponseEntity<String> criarAgendamento(@RequestParam("petId") String petId, @RequestBody AgendamentoManualRequestDto agendamentoManualRequestDto) {
        StatusAgendamento statusAgendamento = agendamentoService.criarAgendamento(petId, agendamentoManualRequestDto);
        String msg;
        if (statusAgendamento.equals(StatusAgendamento.AGENDADO)) {
            msg = "Agendamento realizado com sucesso";
            return ResponseEntity.status(HttpStatus.CREATED).body(msg);
        } else {
            msg = "Agendamento pendente de informações do pet";
            return ResponseEntity.accepted().body(msg);
        }

    }
}
