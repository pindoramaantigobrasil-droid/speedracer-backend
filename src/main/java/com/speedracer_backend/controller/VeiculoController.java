package com.speedracer_backend.controller;

import com.speedracer_backend.dto.VeiculoDTO;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@Tag(name = "Veículos", description = "Endpoints para gerenciamento dos veículos da concessionária")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @Operation(summary = "Listar veículos com paginação")
    @GetMapping("/paginado")
    public Page<VeiculoDTO> listarPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {

        return service.listarTodosPaginado(page, size, sort);
    }

    @Operation(summary = "Listar todos os veículos")
    @GetMapping
    public List<VeiculoDTO> listarTodos() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar veículo por ID")
    @GetMapping("/id/{id}")
    public ResponseEntity<VeiculoDTO> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Buscar veículos por marca")
    @GetMapping("/marca/{marca}")
    public List<VeiculoDTO> buscarPorMarca(@PathVariable String marca) {
        return service.buscarPorMarca(marca);
    }

    @Operation(summary = "Buscar veículos por modelo")
    @GetMapping("/modelo/{modelo}")
    public List<VeiculoDTO> buscarPorModelo(@PathVariable String modelo) {
        return service.buscarPorModelo(modelo);
    }

    @Operation(summary = "Buscar veículos por categoria")
    @GetMapping("/categoria/{categoria}")
    public List<VeiculoDTO> buscarPorCategoria(@PathVariable String categoria) {
        return service.buscarPorCategoria(categoria);
    }

    @Operation(summary = "Listar categorias disponíveis")
    @GetMapping("/categorias")
    public List<String> listarCategorias() {
        return service.listarCategorias();
    }

    @Operation(summary = "Listar apenas veículos disponíveis")
    @GetMapping("/disponiveis")
    public List<VeiculoDTO> listarDisponiveis() {
        return service.listarDisponiveis();
    }

    @Operation(summary = "Buscar veículos por faixa de preço")
    @GetMapping("/preco")
    public List<VeiculoDTO> buscarPorFaixaPreco(
            @RequestParam Double min,
            @RequestParam Double max) {

        return service.buscarPorFaixaPreco(min, max);
    }

    @Operation(summary = "Cadastrar veículo")
    @PostMapping
    public ResponseEntity<VeiculoDTO> cadastrar(
            @Valid @RequestBody Veiculo veiculo) {

        return ResponseEntity.ok(service.salvar(veiculo));
    }

    @Operation(summary = "Atualizar veículo")
    @PutMapping("/{id}")
    public ResponseEntity<VeiculoDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Veiculo veiculo) {

        return ResponseEntity.ok(service.atualizar(id, veiculo));
    }

    @Operation(summary = "Excluir veículo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}