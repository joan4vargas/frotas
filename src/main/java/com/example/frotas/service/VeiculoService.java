package com.example.frotas.service;

import com.example.frotas.dto.VeiculoDTO;
import com.example.frotas.model.Veiculo;
import com.example.frotas.repository.VeiculoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public Page<VeiculoDTO> listar(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDTO);
    }

    public VeiculoDTO buscarPorId(Long id) {
        return toDTO(repository.findById(id).orElseThrow());
    }

    public VeiculoDTO criar(VeiculoDTO dto) {
        Veiculo veiculo = new Veiculo(dto.placa(), dto.modelo(), dto.ano(), dto.status());
        return toDTO(repository.save(veiculo));
    }

    public VeiculoDTO atualizar(Long id, VeiculoDTO dto) {
        Veiculo veiculo = repository.findById(id).orElseThrow();

        veiculo.setPlaca(dto.placa());
        veiculo.setModelo(dto.modelo());
        veiculo.setAno(dto.ano());
        veiculo.setStatus(dto.status());

        return toDTO(repository.save(veiculo));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    private VeiculoDTO toDTO(Veiculo veiculo) {
        return new VeiculoDTO(
                veiculo.getId(),
                veiculo.getPlaca(),
                veiculo.getModelo(),
                veiculo.getAno(),
                veiculo.getStatus()
        );
    }
}