package com.gft.desafio_microservice.service_agendamento.controller;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoManualRequestDto;
import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoResponseDto;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.exception.ErrorResponse;
import com.gft.desafio_microservice.service_agendamento.service.AgendamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @Operation(
            summary = "Listar todos os agendamentos",
            description = "Retorna todos os agendamentos cadastrados no sistema"
    )
    @ApiResponse(responseCode = "200", description = "Lista de agendamentos",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = AgendamentoResponseDto.class))))
    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDto>> listarAgendamentos() {
        return ResponseEntity.ok(agendamentoService.listarAgendamentos());
    }


    @Operation(
            summary = "Buscar agendamento por ID",
            description = "Retorna um agendamento específico com base no ID fornecido"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento encontrado"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponseDto> obterAgendamento(@PathVariable("id") Long id) {
        var response = AgendamentoResponseDto.fromEntity(agendamentoService.obterAgendamento(id));
        return ResponseEntity.ok(response);
    }



    @Operation(
            summary = "Criar novo agendamento manual",
            description = "Realiza o agendamento de serviços para um pet com base no id do pet"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agendamento realizado com sucesso"),
            @ApiResponse(responseCode = "202", description = "Agendamento solicitado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
            @ApiResponse(responseCode = "404", description = "Pet não encontrado")
    })
    @PostMapping(params = "petId")
    public ResponseEntity<String> criarAgendamento(@Parameter(description = "Id do pet", required = true) @RequestParam("petId") String petId, @RequestBody AgendamentoManualRequestDto agendamentoManualRequestDto) {
        StatusAgendamento statusAgendamento = agendamentoService.criarAgendamento(petId, agendamentoManualRequestDto);
        String msg;
        if (statusAgendamento.equals(StatusAgendamento.AGENDADO)) {
            msg = "Agendamento realizado com sucesso";
            return ResponseEntity.status(HttpStatus.CREATED).body(msg);
        } else {
            msg = "Agendamento solicitado";
            return ResponseEntity.accepted().body(msg);
        }

    }


    @Operation(
            summary = "Atualizar data e horário do agendamento",
            description = "Atualiza a data e horário de um agendamento específico com base no ID fornecido"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Horário do agendamento atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @PatchMapping("{id}")
    public ResponseEntity<String> atualizarHorarioAgendamento(
            @PathVariable("id") Long id,
            @RequestParam
            @Parameter(name = "Horario",description = "Formato: dd/MM/YYYY HH:mm", required = true, example = "01/01/2022 10:00")
            @Valid
            @Pattern(regexp = "^([123]0|[012][1-9]|31)/(0[1-9]|1[012])/(19[0-9]{2}|2[0-9]{3}) ([01][0-9]|2[0-3]):([0-5][0-9])$", message = "Formato de data invalido")
            String novoHorario) {
        agendamentoService.atualizarHorarioAgendamento(id, novoHorario);
        return ResponseEntity.status(HttpStatus.OK).body("Horário do agendamento atualizado com sucesso");
    }


    @Operation(
            summary = "Cancela um agendamento",
            description = "Cancela um agendamento específico com base no ID fornecido"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento cancelado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @PatchMapping("{id}/cancelar")
    public ResponseEntity<String> cancelarAgendamento(@PathVariable("id") Long id) {
        agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.status(HttpStatus.OK).body("Agendamento cancelado com sucesso");
    }

    @Operation(
            summary = "Deleta um agendamento",
            description = "Deleta um agendamento específico com base no ID fornecido"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento deletado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @DeleteMapping("{id}")
    public ResponseEntity<String> deletarAgendamento(@PathVariable("id") Long id) {
        agendamentoService.deletarAgendamento(id);
        return ResponseEntity.status(HttpStatus.OK).body("Agendamento deletado com sucesso");
    }
}
