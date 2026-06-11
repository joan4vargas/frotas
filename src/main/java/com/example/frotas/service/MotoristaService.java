package com.example.frotas.service;

import com.example.frotas.dto.MotoristaDTO;
import com.example.frotas.model.Motorista;
import com.example.frotas.repository.MotoristaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MotoristaService {

    private final MotoristaRepository repository;

    public MotoristaService(MotoristaRepository repository) {
        this.repository = repository;
    }

    public Page<MotoristaDTO> listar(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDTO);
    }

    public MotoristaDTO buscarPorId(Long id) {
        return toDTO(repository.findById(id).orElseThrow());
    }

    public MotoristaDTO criar(MotoristaDTO dto) {
        Motorista motorista = new Motorista(dto.nome(), dto.cnh(), dto.bloqueado());
        return toDTO(repository.save(motorista));
    }

    public MotoristaDTO atualizar(Long id, MotoristaDTO dto) {
        Motorista motorista = repository.findById(id).orElseThrow();

        motorista.setNome(dto.nome());
        motorista.setCnh(dto.cnh());
        motorista.setBloqueado(dto.bloqueado());

        return toDTO(repository.save(motorista));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    private MotoristaDTO toDTO(Motorista motorista) {
        return new MotoristaDTO(
                motorista.getId(),
                motorista.getNome(),
                motorista.getCnh(),
                motorista.getBloqueado()
        );
    }
}