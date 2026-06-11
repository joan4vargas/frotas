package com.example.frotas.dto;

import com.example.frotas.model.StatusViagem;

import java.time.LocalDateTime;

public record ViagemResponseDTO(
        Long id,
        String placaVeiculo,
        String motorista,
        String origem,
        String destino,
        LocalDateTime inicio,
        LocalDateTime fim,
        StatusViagem status,
        Double custoEstimado
) {
}