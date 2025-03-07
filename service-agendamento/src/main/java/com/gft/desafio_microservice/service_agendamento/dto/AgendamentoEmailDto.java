package com.gft.desafio_microservice.service_agendamento.dto;

import com.gft.desafio_microservice.service_agendamento.entity.Agendamento;
import com.gft.desafio_microservice.service_agendamento.util.DateFormatter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AgendamentoEmailDto {
    private Long id;
    private String nomePet;
    private String nomeTutor;
    private String emailTutor;
    private String dataAgendamento;
    private String horarioAgendamento;
    private String status;
    private List<String> cuidados;

    public static AgendamentoEmailDto fromEntity(Agendamento agendamento) {

        var agendamentoEmailDto = new AgendamentoEmailDto();
        agendamentoEmailDto.setId(agendamento.getId());
        agendamentoEmailDto.setNomePet(agendamento.getPet().getNome());
        agendamentoEmailDto.setNomeTutor(agendamento.getPet().getTutor());
        agendamentoEmailDto.setEmailTutor(agendamento.getPet().getEmailTutor());
        agendamentoEmailDto.setCuidados(agendamento.getCuidados());
        agendamentoEmailDto.setStatus(agendamento.getStatus().toString());

        if (agendamento.getData() != null) {
            String[] dataAgendamento = DateFormatter.convertToString(agendamento.getData()).split(" ");
            agendamentoEmailDto.setDataAgendamento(dataAgendamento[0]);
            agendamentoEmailDto.setHorarioAgendamento(dataAgendamento[1]);
        }

        return agendamentoEmailDto;
    }
}
