package com.speedracer_backend.repository;

import com.speedracer_backend.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarcaContainingIgnoreCase(String marca);

    List<Veiculo> findByModeloContainingIgnoreCase(String modelo);

    List<Veiculo> findByDisponivelTrue();

    List<Veiculo> findByPrecoBetween(Double min, Double max);

    List<Veiculo> findByCategoriaContainingIgnoreCase(String categoria);
}