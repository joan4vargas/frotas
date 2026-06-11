package com.example.frotas.padrao.chain;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.exception.RegraNegocioException;
import com.example.frotas.model.Motorista;
import com.example.frotas.model.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoDataViagem extends ValidadorViagem {

    @Override
    protected void verificar(
            ViagemRequestDTO dto,
            Veiculo veiculo,
            Motorista motorista
    ) {
        if (!dto.fim().isAfter(dto.inicio())) {
            throw new RegraNegocioException("A data final deve ser posterior à data inicial.");
        }
    }
}