package com.example.frotas.dto;

import jakarta.validation.constraints.NotBlank;

public record MotoristaDTO(
        Long id,
        @NotBlank String nome,
        @NotBlank String cnh,
        Boolean bloqueado
) {
}