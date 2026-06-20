package com.speedracer_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "veiculos")
@Data
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Marca é obrigatória")
    private String marca;

    @NotBlank(message = "Modelo é obrigatório")
    private String modelo;

    @NotNull(message = "Ano é obrigatório")
    private Integer ano;

    private String cor;

    private String combustivel;

    @NotNull(message = "Preço é obrigatório")
    private Double preco;

    private Integer quilometragem;

    private String imagem;

    private Boolean disponivel = true;

    private String cambio;

    private Integer portas;

    private String categoria;
}