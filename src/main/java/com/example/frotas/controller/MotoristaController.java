package com.example.frotas.controller;

import com.example.frotas.dto.MotoristaDTO;
import com.example.frotas.service.MotoristaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/motoristas")
public class MotoristaController {

    private final MotoristaService service;

    public MotoristaController(MotoristaService service) {
        this.service = service;
    }

    @GetMapping
    public Page<MotoristaDTO> listar(Pageable pageable) {
        return service.listar(pageable);
    }

    @GetMapping("/{id}")
    public MotoristaDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public MotoristaDTO criar(@RequestBody @Valid MotoristaDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public MotoristaDTO atualizar(@PathVariable Long id, @RequestBody @Valid MotoristaDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}