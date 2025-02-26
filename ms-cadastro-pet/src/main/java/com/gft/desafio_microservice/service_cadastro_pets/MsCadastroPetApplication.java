package com.gft.desafio_microservice.service_cadastro_pets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsCadastroPetApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsCadastroPetApplication.class, args);
	}

}
