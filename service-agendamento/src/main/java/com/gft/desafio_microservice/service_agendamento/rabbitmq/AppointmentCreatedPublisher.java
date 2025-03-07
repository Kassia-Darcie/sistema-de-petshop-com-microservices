package com.gft.desafio_microservice.service_agendamento.rabbitmq;

import com.gft.desafio_microservice.service_agendamento.dto.AgendamentoEmailDto;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppointmentCreatedPublisher {
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.agendamento-exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key.appointment-created}")
    private String routingKey;

    public void sendAppointmentCreated(AgendamentoEmailDto agendamentoEmailDto) {
        rabbitTemplate.convertAndSend(exchange, routingKey, agendamentoEmailDto);
        log.info("Publicando o evento appointment-created: {}", agendamentoEmailDto);
    }
}
