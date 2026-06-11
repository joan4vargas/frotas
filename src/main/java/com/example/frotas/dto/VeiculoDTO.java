package com.example.frotas.dto;

import com.example.frotas.model.StatusVeiculo;
import jakarta.validation.constraints.NotBlank;

public record VeiculoDTO(
        Long id,
        @NotBlank String placa,
        @NotBlank String modelo,
        Integer ano,
        StatusVeiculo status
) {
}