package com.gft.desafio_microservice.service_agendamento.controller;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoManualRequestDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("api/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @GetMapping
    public ResponseEntity<List<Agendamento>> listarAgendamentos() {
        return ResponseEntity.ok(agendamentoService.listarAgendamentos());
    }

    @GetMapping("/{id}")
    public String obterAgendamento(@RequestParam String param) {
        return new String();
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

    @PatchMapping("{id}")
    public ResponseEntity<String> atualizarHorarioAgendamento(@PathVariable("id") Long id, @RequestParam String novoHorario) {
        agendamentoService.atualizarHorarioAgendamento(id, novoHorario);
        return ResponseEntity.status(HttpStatus.OK).body("Horário do agendamento atualizado com sucesso");
    }

    @PatchMapping("{id}/cancelar")
    public ResponseEntity<String> cancelarAgendamento(@PathVariable("id") Long id) {
        agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.status(HttpStatus.OK).body("Agendamento cancelado com sucesso");
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deletarAgendamento(@PathVariable("id") Long id) {
        agendamentoService.deletarAgendamento(id);
        return ResponseEntity.status(HttpStatus.OK).body("Agendamento deletado com sucesso");
    }
}
