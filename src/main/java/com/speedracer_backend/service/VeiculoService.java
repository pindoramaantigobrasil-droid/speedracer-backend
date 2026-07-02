package com.speedracer_backend.service;

import com.speedracer_backend.dto.VeiculoDTO;
import com.speedracer_backend.exception.VeiculoNaoEncontradoException;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.repository.VeiculoRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    private VeiculoDTO converterParaDTO(Veiculo veiculo) {
        return new VeiculoDTO(
                veiculo.getId(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getAno(),
                veiculo.getCor(),
                veiculo.getCombustivel(),
                veiculo.getPreco(),
                veiculo.getQuilometragem(),
                veiculo.getImagem(),
                veiculo.getDisponivel(),
                veiculo.getCambio(),
                veiculo.getPortas(),
                veiculo.getCategoria()
        );
    }

    public Page<VeiculoDTO> listarTodosPaginado(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        return repository.findAll(pageable)
                .map(this::converterParaDTO);
    }

    public List<VeiculoDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public VeiculoDTO buscarPorId(Long id) {

    Veiculo veiculo = repository.findById(id)
            .orElseThrow(() ->
                    new VeiculoNaoEncontradoException(
                            "Veículo com ID " + id + " não foi encontrado."
                    )
            );

    return converterParaDTO(veiculo);

}

    public List<VeiculoDTO> buscarPorMarca(String marca) {
        return repository.findByMarcaContainingIgnoreCase(marca)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public List<VeiculoDTO> buscarPorModelo(String modelo) {
        return repository.findByModeloContainingIgnoreCase(modelo)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public List<VeiculoDTO> listarDisponiveis() {
        return repository.findByDisponivelTrue()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public List<VeiculoDTO> buscarPorCategoria(String categoria) {
        return repository.findByCategoriaContainingIgnoreCase(categoria)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // NOVO MÉTODO
    public List<String> listarCategorias() {
        return repository.buscarCategorias();
    }

    public List<VeiculoDTO> buscarPorFaixaPreco(Double min, Double max) {
        return repository.findByPrecoBetween(min, max)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public VeiculoDTO salvar(Veiculo veiculo) {

        Veiculo salvo = repository.save(veiculo);

        return converterParaDTO(salvo);
    }

    public VeiculoDTO atualizar(Long id, Veiculo veiculoAtualizado) {

        Veiculo veiculo = repository.findById(id)
                .orElseThrow(() ->
                        new VeiculoNaoEncontradoException(
                                "Veículo com ID " + id + " não foi encontrado."
                        )
                );

        veiculo.setMarca(veiculoAtualizado.getMarca());
        veiculo.setModelo(veiculoAtualizado.getModelo());
        veiculo.setAno(veiculoAtualizado.getAno());
        veiculo.setCor(veiculoAtualizado.getCor());
        veiculo.setCombustivel(veiculoAtualizado.getCombustivel());
        veiculo.setPreco(veiculoAtualizado.getPreco());
        veiculo.setQuilometragem(veiculoAtualizado.getQuilometragem());
        veiculo.setImagem(veiculoAtualizado.getImagem());
        veiculo.setDisponivel(veiculoAtualizado.getDisponivel());
        veiculo.setCambio(veiculoAtualizado.getCambio());
        veiculo.setPortas(veiculoAtualizado.getPortas());
        veiculo.setCategoria(veiculoAtualizado.getCategoria());

        Veiculo atualizado = repository.save(veiculo);

        return converterParaDTO(atualizado);
    }

    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new VeiculoNaoEncontradoException(
                    "Veículo com ID " + id + " não foi encontrado."
            );
        }

        repository.deleteById(id);
    }
}