package com.example.frotas.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ViagemRequestDTO(
        @NotNull Long veiculoId,
        @NotNull Long motoristaId,
        @NotNull Long rotaId,
        @NotNull LocalDateTime inicio,
        @NotNull LocalDateTime fim,
        String tipoCusto
) {
}