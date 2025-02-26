package com.gft.desafio_microservice.service_cadastro_pets.entity;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import com.gft.desafio_microservice.service_cadastro_pets.enuns.Especie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "tb_pets")
@Data
@NoArgsConstructor
public class Pet {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(nullable = false)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Especie especie;
    private String tutor;
    private String emailTutor;
    @Column(columnDefinition = "VARCHAR(50) DEFAULT 'Sem raça definida'")
    private String raca;
    private Integer idade;
    private Double peso;
    private String cor;
    private String descricao;
    private String imagem;

}
