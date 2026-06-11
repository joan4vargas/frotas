package com.example.frotas.controller;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.dto.ViagemResponseDTO;
import com.example.frotas.model.StatusViagem;
import com.example.frotas.service.ViagemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/viagens")
public class ViagemController {

    private final ViagemService service;

    public ViagemController(ViagemService service) {
        this.service = service;
    }

    @GetMapping
    public Page<ViagemResponseDTO> listar(Pageable pageable) {
        return service.listar(pageable);
    }

    @GetMapping("/{id}")
    public ViagemResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ViagemResponseDTO criar(@RequestBody @Valid ViagemRequestDTO dto) {
        return service.criar(dto);
    }

    @PatchMapping("/{id}/status")
    public ViagemResponseDTO atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusViagem status
    ) {
        return service.atualizarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}