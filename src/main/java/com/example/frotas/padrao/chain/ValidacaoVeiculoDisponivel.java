package com.example.frotas.padrao.chain;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.exception.RegraNegocioException;
import com.example.frotas.model.Motorista;
import com.example.frotas.model.StatusVeiculo;
import com.example.frotas.model.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoVeiculoDisponivel extends ValidadorViagem {

    @Override
    protected void verificar(
            ViagemRequestDTO dto,
            Veiculo veiculo,
            Motorista motorista
    ) {
        if (veiculo.getStatus() == StatusVeiculo.MANUTENCAO) {
            throw new RegraNegocioException("Veículo em manutenção não pode ser usado.");
        }
    }
}