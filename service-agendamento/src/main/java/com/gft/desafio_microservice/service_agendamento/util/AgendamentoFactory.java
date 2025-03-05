package com.gft.desafio_microservice.service_agendamento.util;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoManualRequestDto;
import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.entity.Pet;
import com.gft.desafio_microservice.service_agendamento.enuns.StatusAgendamento;
import com.gft.desafio_microservice.service_agendamento.enuns.TipoCuidado;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

@Component
public class AgendamentoFactory {

    public static Agendamento criarAgendamentoAutomatico(Pet pet){
        var agendamento = new Agendamento();
        agendamento.setData(null);
        agendamento.setPet(pet);
        agendamento.setStatus(StatusAgendamento.PENDENTE);
        var cuidado = defineTipoDeCuidado(pet);
        agendamento.getCuidados().add(cuidado.toString());

        return agendamento;
    }

    private static TipoCuidado defineTipoDeCuidado(Pet pet) {
        String[] idadeArray = pet.getIdade().split(" ");
        boolean filhote = idadeArray[1].equals("meses");
        int valorIdade = Integer.parseInt(idadeArray[0]);
        boolean ehFilhoteComMenosDe6Meses = filhote && valorIdade < 6;
        boolean ehIdoso = !filhote && valorIdade > 10;
        boolean ehCachorro = pet.getEspecie().equalsIgnoreCase("cachorro");

        if (ehFilhoteComMenosDe6Meses) {
            return TipoCuidado.VACINA;
        } else if (ehIdoso) {
            return TipoCuidado.CONSULTA;
        } else if (ehCachorro) {
            return TipoCuidado.BANHO_E_TOSA;
        } else {
            return TipoCuidado.CONSULTA;
        }
    }

    public static Agendamento criarAgendamentoManual(AgendamentoManualRequestDto agendamentoManualDto, Pet pet) {
        Agendamento agendamento = new Agendamento();
        agendamento.setData(LocalDateTime.parse(agendamentoManualDto.data(), DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        agendamento.setPet(pet);
        agendamento.setStatus(StatusAgendamento.AGENDADO);
        for (String cuidado : agendamentoManualDto.cuidados()) {
            agendamento.getCuidados().add(cuidado);
        }
        return agendamento;
    }
}
