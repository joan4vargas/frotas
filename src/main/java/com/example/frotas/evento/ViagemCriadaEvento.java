package com.example.frotas.evento;

public record ViagemCriadaEvento(
        Long viagemId,
        String placa,
        String motorista
) {
}