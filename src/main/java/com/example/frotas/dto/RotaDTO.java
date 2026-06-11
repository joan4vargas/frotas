package com.example.frotas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record RotaDTO(
        Long id,
        @NotBlank String origem,
        @NotBlank String destino,
        @Positive Double distanciaKm
) {
}