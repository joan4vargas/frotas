package com.example.frotas.padrao.adapter;

import org.springframework.stereotype.Component;

@Component("BETA")
public class GpsBetaAdapter implements ServicoGps {

    private final GpsBetaExterno externo = new GpsBetaExterno();

    @Override
    public String localizarVeiculo(String placa) {
        return externo.getPosition(placa);
    }
}