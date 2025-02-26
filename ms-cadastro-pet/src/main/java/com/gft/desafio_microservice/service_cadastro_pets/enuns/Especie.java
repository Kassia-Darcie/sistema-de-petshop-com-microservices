package com.gft.desafio_microservice.service_cadastro_pets.enuns;

public enum Especie {
   CACHORRO("cachorro"),
   GATO("gato");

   private String especie;

   Especie(String especie) {
      this.especie = especie;
   }

   public String getEspecie() {
      return especie;
   }

}
