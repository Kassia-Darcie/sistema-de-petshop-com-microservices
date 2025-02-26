package com.gft.desafio_microservice.service_cadastro_pets.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.RequestInterceptor;

@Configuration
public class CatAPIFeignConfig {
   @Value("${catAPI.key}")
   private String apiKey;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
	   requestTemplate.header("x-api-key", apiKey);
        };
    }
}
