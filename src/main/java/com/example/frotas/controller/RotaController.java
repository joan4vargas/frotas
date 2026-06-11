package com.example.frotas.controller;

import com.example.frotas.dto.RotaDTO;
import com.example.frotas.service.RotaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rotas")
public class RotaController {

    private final RotaService service;

    public RotaController(RotaService service) {
        this.service = service;
    }

    @GetMapping
    public Page<RotaDTO> listar(Pageable pageable) {
        return service.listar(pageable);
    }

    @GetMapping("/{id}")
    public RotaDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public RotaDTO criar(@RequestBody @Valid RotaDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public RotaDTO atualizar(@PathVariable Long id, @RequestBody @Valid RotaDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}