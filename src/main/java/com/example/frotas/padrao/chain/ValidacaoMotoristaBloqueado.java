package com.example.frotas.padrao.chain;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.exception.RegraNegocioException;
import com.example.frotas.model.Motorista;
import com.example.frotas.model.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoMotoristaBloqueado extends ValidadorViagem {

    @Override
    protected void verificar(
            ViagemRequestDTO dto,
            Veiculo veiculo,
            Motorista motorista
    ) {
        if (Boolean.TRUE.equals(motorista.getBloqueado())) {
            throw new RegraNegocioException("Motorista bloqueado não pode receber viagem.");
        }
    }
}