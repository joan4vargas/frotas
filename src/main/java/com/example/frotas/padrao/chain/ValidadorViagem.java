package com.example.frotas.padrao.chain;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.model.Motorista;
import com.example.frotas.model.Veiculo;

public abstract class ValidadorViagem {

    private ValidadorViagem proximo;

    public ValidadorViagem ligarCom(ValidadorViagem proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(ViagemRequestDTO dto, Veiculo veiculo, Motorista motorista) {
        verificar(dto, veiculo, motorista);

        if (proximo != null) {
            proximo.validar(dto, veiculo, motorista);
        }
    }

    protected abstract void verificar(
            ViagemRequestDTO dto,
            Veiculo veiculo,
            Motorista motorista
    );
}