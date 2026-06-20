package com.speedracer_backend.service;

import com.speedracer_backend.dto.DashboardDTO;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final VeiculoRepository repository;

    public DashboardService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public DashboardDTO obterEstatisticas() {

        List<Veiculo> veiculos = repository.findAll();

        long totalVeiculos = veiculos.size();

        long veiculosDisponiveis = veiculos.stream()
                .filter(v -> Boolean.TRUE.equals(v.getDisponivel()))
                .count();

        double valorEstoque = veiculos.stream()
                .mapToDouble(v -> v.getPreco() != null ? v.getPreco() : 0.0)
                .sum();

        Map<String, Long> contagemMarcas = new HashMap<>();

        for (Veiculo veiculo : veiculos) {

            String marca = veiculo.getMarca();

            if (marca != null) {
                contagemMarcas.put(
                        marca,
                        contagemMarcas.getOrDefault(marca, 0L) + 1
                );
            }
        }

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