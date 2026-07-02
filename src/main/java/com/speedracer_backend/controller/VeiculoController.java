package com.speedracer_backend.controller;

import com.speedracer_backend.dto.VeiculoDTO;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@RequiredArgsConstructor
@Tag(
        name = "Veículos",
        description = "Endpoints para gerenciamento dos veículos da concessionária"
)
public class VeiculoController {

    private final VeiculoService service;

    @Operation(summary = "Listar veículos com paginação")
    @GetMapping("/paginado")
    public ResponseEntity<Page<VeiculoDTO>> listarPaginado(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sort

    ) {

        return ResponseEntity.ok(
                service.listarTodosPaginado(page, size, sort)
        );

    }

    @Operation(summary = "Listar todos os veículos")
    @GetMapping
    public ResponseEntity<List<VeiculoDTO>> listarTodos() {

        return ResponseEntity.ok(
                service.listarTodos()
        );

    }

    @Operation(summary = "Buscar veículo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<VeiculoDTO> buscarPorId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                service.buscarPorId(id)
        );

    }

    @Operation(summary = "Buscar veículos por marca")
    @GetMapping("/marca/{marca}")
    public ResponseEntity<List<VeiculoDTO>> buscarPorMarca(
            @PathVariable String marca
    ) {

        return ResponseEntity.ok(
                service.buscarPorMarca(marca)
        );

    }

    @Operation(summary = "Buscar veículos por modelo")
    @GetMapping("/modelo/{modelo}")
    public ResponseEntity<List<VeiculoDTO>> buscarPorModelo(
            @PathVariable String modelo
    ) {

        return ResponseEntity.ok(
                service.buscarPorModelo(modelo)
        );

    }

    @Operation(summary = "Buscar veículos por categoria")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<VeiculoDTO>> buscarPorCategoria(
            @PathVariable String categoria
    ) {

        return ResponseEntity.ok(
                service.buscarPorCategoria(categoria)
        );

    }

    @Operation(summary = "Listar categorias disponíveis")
    @GetMapping("/categorias")
    public ResponseEntity<List<String>> listarCategorias() {

        return ResponseEntity.ok(
                service.listarCategorias()
        );

    }

    @Operation(summary = "Listar apenas veículos disponíveis")
    @GetMapping("/disponiveis")
    public ResponseEntity<List<VeiculoDTO>> listarDisponiveis() {

        return ResponseEntity.ok(
                service.listarDisponiveis()
        );

    }

    @Operation(summary = "Buscar veículos por faixa de preço")
    @GetMapping("/preco")
    public ResponseEntity<List<VeiculoDTO>> buscarPorFaixaPreco(

            @RequestParam Double min,

            @RequestParam Double max

    ) {

        return ResponseEntity.ok(
                service.buscarPorFaixaPreco(min, max)
        );

    }

    @Operation(summary = "Cadastrar veículo")
    @PostMapping
    public ResponseEntity<VeiculoDTO> cadastrar(
            @Valid @RequestBody Veiculo veiculo
    ) {

        VeiculoDTO dto = service.salvar(veiculo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);

    }

    @Operation(summary = "Atualizar veículo")
    @PutMapping("/{id}")
    public ResponseEntity<VeiculoDTO> atualizar(

            @PathVariable Long id,

            @Valid @RequestBody Veiculo veiculo

    ) {

        VeiculoDTO dto = service.atualizar(id, veiculo);

        return ResponseEntity.ok(dto);

    }

    @Operation(summary = "Excluir veículo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id
    ) {

        service.deletar(id);

        return ResponseEntity.noContent().build();

    }

}