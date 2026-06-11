package com.example.frotas.padrao.chain;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.model.Motorista;
import com.example.frotas.model.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class CadeiaValidacaoViagem {

    private final ValidacaoMotoristaBloqueado validacaoMotoristaBloqueado;
    private final ValidacaoVeiculoDisponivel validacaoVeiculoDisponivel;
    private final ValidacaoDataViagem validacaoDataViagem;

    public CadeiaValidacaoViagem(
            ValidacaoMotoristaBloqueado validacaoMotoristaBloqueado,
            ValidacaoVeiculoDisponivel validacaoVeiculoDisponivel,
            ValidacaoDataViagem validacaoDataViagem
    ) {
        this.validacaoMotoristaBloqueado = validacaoMotoristaBloqueado;
        this.validacaoVeiculoDisponivel = validacaoVeiculoDisponivel;
        this.validacaoDataViagem = validacaoDataViagem;
    }

    public void validar(ViagemRequestDTO dto, Veiculo veiculo, Motorista motorista) {
        validacaoMotoristaBloqueado
                .ligarCom(validacaoVeiculoDisponivel)
                .ligarCom(validacaoDataViagem);

        validacaoMotoristaBloqueado.validar(dto, veiculo, motorista);
    }
}