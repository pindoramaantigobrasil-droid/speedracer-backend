package com.speedracer_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VeiculoDTO {

    private Long id;

    private String marca;

    private String modelo;

    private Integer ano;

    private String cor;

    private String combustivel;

    private Double preco;

    private Integer quilometragem;

    private String imagem;

    private Boolean disponivel;

    private String cambio;

    private Integer portas;

    private String categoria;

}