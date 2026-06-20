package com.speedracer_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {

    private Long totalVeiculos;

    private Long veiculosDisponiveis;

    private Double valorEstoque;

    private String marcaMaisCadastrada;
}