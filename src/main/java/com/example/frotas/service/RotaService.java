package com.example.frotas.service;

import com.example.frotas.dto.RotaDTO;
import com.example.frotas.model.Rota;
import com.example.frotas.repository.RotaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RotaService {

    private final RotaRepository repository;

    public RotaService(RotaRepository repository) {
        this.repository = repository;
    }

    public Page<RotaDTO> listar(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDTO);
    }

    public RotaDTO buscarPorId(Long id) {
        return toDTO(repository.findById(id).orElseThrow());
    }

    public RotaDTO criar(RotaDTO dto) {
        Rota rota = new Rota(dto.origem(), dto.destino(), dto.distanciaKm());
        return toDTO(repository.save(rota));
    }

    public RotaDTO atualizar(Long id, RotaDTO dto) {
        Rota rota = repository.findById(id).orElseThrow();

        rota.setOrigem(dto.origem());
        rota.setDestino(dto.destino());
        rota.setDistanciaKm(dto.distanciaKm());

        return toDTO(repository.save(rota));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    private RotaDTO toDTO(Rota rota) {
        return new RotaDTO(
                rota.getId(),
                rota.getOrigem(),
                rota.getDestino(),
                rota.getDistanciaKm()
        );
    }
}