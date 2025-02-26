package com.gft.desafio_microservice.service_cadastro_pets.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gft.desafio_microservice.service_cadastro_pets.client.dto.CatApiBreedResponse;
import com.gft.desafio_microservice.service_cadastro_pets.config.CatAPIFeignConfig;

@FeignClient(name = "catAPI", url = "https://api.thecatapi.com/v1", configuration = CatAPIFeignConfig.class)
public interface CatApiClient {

   @GetMapping(value = "/breeds/search")
   List<CatApiBreedResponse> buscarRaca(@RequestParam("q") String nomeRaca);
}
