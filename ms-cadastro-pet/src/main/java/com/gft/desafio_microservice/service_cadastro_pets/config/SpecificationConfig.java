package com.gft.desafio_microservice.service_cadastro_pets.config;

import java.util.List;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import net.kaczmarzyk.spring.data.jpa.web.SpecificationArgumentResolver;

@Configuration
public class SpecificationConfig implements WebMvcConfigurer {

   @Override
   public void addArgumentResolvers(
	 List<HandlerMethodArgumentResolver> resolvers) {
      resolvers.add(new SpecificationArgumentResolver());
   }

}
