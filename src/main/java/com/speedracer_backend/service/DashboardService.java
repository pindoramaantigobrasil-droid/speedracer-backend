package com.speedracer_backend.service;

import com.speedracer_backend.dto.DashboardDTO;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final VeiculoRepository repository;

    public DashboardDTO obterEstatisticas() {

        List<Veiculo> veiculos = repository.findAll();

        long totalVeiculos = veiculos.size();

        long veiculosDisponiveis = veiculos.stream()
                .filter(v -> Boolean.TRUE.equals(v.getDisponivel()))
                .count();

        double valorEstoque = veiculos.stream()
                .map(Veiculo::getPreco)
                .filter(preco -> preco != null)
                .mapToDouble(Double::doubleValue)
                .sum();

        Map<String, Long> contagemMarcas = veiculos.stream()
                .map(Veiculo::getMarca)
                .filter(marca -> marca != null && !marca.isBlank())
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        String marcaMaisCadastrada = contagemMarcas.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Nenhuma");

        return new DashboardDTO(
                totalVeiculos,
                veiculosDisponiveis,
                valorEstoque,
                marcaMaisCadastrada
        );
    }

}