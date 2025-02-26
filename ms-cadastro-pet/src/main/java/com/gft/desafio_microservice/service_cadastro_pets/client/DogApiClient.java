package com.gft.desafio_microservice.service_cadastro_pets.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gft.desafio_microservice.service_cadastro_pets.client.dto.DogApiBreedResponse;
import com.gft.desafio_microservice.service_cadastro_pets.config.CatAPIFeignConfig;

@FeignClient(name = "dogAPI", url = "https://api.thedogapi.com/v1", configuration = CatAPIFeignConfig.class)
public interface DogApiClient {

   @GetMapping(value = "/breeds/search")
   List<DogApiBreedResponse> buscarRaca(@RequestParam("q") String nomeRaca);
}
