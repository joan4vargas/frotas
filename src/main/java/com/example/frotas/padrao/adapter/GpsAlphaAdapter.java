package com.example.frotas.padrao.adapter;

import org.springframework.stereotype.Component;

@Component("ALPHA")
public class GpsAlphaAdapter implements ServicoGps {

    private final GpsAlphaExterno externo = new GpsAlphaExterno();

    @Override
    public String localizarVeiculo(String placa) {
        return externo.buscarPorPlaca(placa);
    }
}