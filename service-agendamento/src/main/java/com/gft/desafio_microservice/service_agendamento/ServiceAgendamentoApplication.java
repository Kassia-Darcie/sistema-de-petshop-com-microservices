package com.gft.desafio_microservice.service_agendamento;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class ServiceAgendamentoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceAgendamentoApplication.class, args);
	}

}
