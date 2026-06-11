package com.example.frotas.padrao.factory;

import com.example.frotas.model.*;

import java.time.LocalDateTime;

public class ViagemFactory {

    public static Viagem criarAgendamento(
            Veiculo veiculo,
            Motorista motorista,
            Rota rota,
            LocalDateTime inicio,
            LocalDateTime fim,
            double custo
    ) {
        Viagem viagem = new Viagem();

        viagem.setVeiculo(veiculo);
        viagem.setMotorista(motorista);
        viagem.setRota(rota);
        viagem.setInicio(inicio);
        viagem.setFim(fim);
        viagem.setStatus(StatusViagem.AGENDADA);
        viagem.setCustoEstimado(custo);

        return viagem;
    }
}