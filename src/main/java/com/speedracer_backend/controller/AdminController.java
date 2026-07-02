package com.speedracer_backend.controller;

import com.speedracer_backend.dto.VeiculoDTO;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Painel Administrativo")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final VeiculoService veiculoService;

    @GetMapping("/veiculos")
    @Operation(summary = "Listar todos os veículos")
    public ResponseEntity<List<VeiculoDTO>> listarTodos() {

        return ResponseEntity.ok(
                veiculoService.listarTodos()
        );

    }

    @GetMapping("/veiculos/{id}")
    @Operation(summary = "Buscar veículo por ID")
    public ResponseEntity<VeiculoDTO> buscarPorId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                veiculoService.buscarPorId(id)
        );

    }

    @PostMapping("/veiculos")
    @Operation(summary = "Cadastrar veículo")
    public ResponseEntity<VeiculoDTO> cadastrar(
            @Valid @RequestBody Veiculo veiculo
    ) {

        VeiculoDTO dto = veiculoService.salvar(veiculo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);

    }

    @PutMapping("/veiculos/{id}")
    @Operation(summary = "Atualizar veículo")
    public ResponseEntity<VeiculoDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Veiculo veiculo
    ) {

        VeiculoDTO dto = veiculoService.atualizar(id, veiculo);

        return ResponseEntity.ok(dto);

    }

    @DeleteMapping("/veiculos/{id}")
    @Operation(summary = "Excluir veículo")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {

        veiculoService.deletar(id);

        return ResponseEntity.noContent().build();

    }

}