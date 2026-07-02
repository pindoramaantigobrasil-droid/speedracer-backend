package com.speedracer_backend.repository;

import com.speedracer_backend.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarcaContainingIgnoreCase(String marca);

    List<Veiculo> findByModeloContainingIgnoreCase(String modelo);

    List<Veiculo> findByCategoriaContainingIgnoreCase(String categoria);

    List<Veiculo> findByDisponivelTrue();

    List<Veiculo> findByPrecoBetween(Double min, Double max);

    List<Veiculo> findByAnoGreaterThanEqual(Integer ano);

    List<Veiculo> findByMarcaIgnoreCase(String marca);

    List<Veiculo> findByCategoriaIgnoreCase(String categoria);

    @Query("""
            SELECT DISTINCT v.categoria
            FROM Veiculo v
            WHERE v.categoria IS NOT NULL
              AND v.categoria <> ''
            ORDER BY v.categoria
            """)
    List<String> buscarCategorias();

    @Query("""
            SELECT DISTINCT v.marca
            FROM Veiculo v
            WHERE v.marca IS NOT NULL
              AND v.marca <> ''
            ORDER BY v.marca
            """)
    List<String> buscarMarcas();

}