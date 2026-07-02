package com.speedracer_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "veiculos")
@Data
@NoArgsConstructor
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Marca é obrigatória")
    @Column(nullable = false, length = 100)
    private String marca;

    @NotBlank(message = "Modelo é obrigatório")
    @Column(nullable = false, length = 100)
    private String modelo;

    @NotNull(message = "Ano é obrigatório")
    @Min(value = 1900, message = "Ano inválido")
    @Column(nullable = false)
    private Integer ano;

    @Column(length = 50)
    private String cor;

    @Column(length = 50)
    private String combustivel;

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.0", inclusive = false, message = "Preço deve ser maior que zero")
    @Column(nullable = false)
    private Double preco;

    @Min(value = 0, message = "Quilometragem não pode ser negativa")
    @Column(name = "quilometragem")
    private Integer quilometragem;

    @Column(length = 500)
    private String imagem;

    @Column(nullable = false)
    private Boolean disponivel = true;

    @Column(length = 50)
    private String cambio;

    @Min(value = 2, message = "Número de portas inválido")
    private Integer portas;

    @Column(length = 100)
    private String categoria;

}