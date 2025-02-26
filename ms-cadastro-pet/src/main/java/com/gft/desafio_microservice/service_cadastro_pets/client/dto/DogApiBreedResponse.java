package com.gft.desafio_microservice.service_cadastro_pets.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DogApiBreedResponse(
      Integer id,
      String name,
      WeightDto weight,
      HeightDto height,
      @JsonProperty("life_span") String lifeSpan,
      @JsonProperty("reference_image_id") String referenceImageId) {
   public record WeightDto(String imperial, String metric) {

   }

   public record HeightDto(String imperial, String metric) {

   }

   public String getImageUrl() {
      return String.format("https://cdn2.thedogapi.com/images/%s.jpg",
	    referenceImageId);
   }

}
