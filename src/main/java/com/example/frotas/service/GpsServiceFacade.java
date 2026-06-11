package com.example.frotas.service;

import com.example.frotas.padrao.adapter.ServicoGps;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class GpsServiceFacade {

    private final Map<String, ServicoGps> servicosGps;

    public GpsServiceFacade(Map<String, ServicoGps> servicosGps) {
        this.servicosGps = servicosGps;
    }

    public String localizar(String provedor, String placa) {
        ServicoGps servico = servicosGps.get(provedor.toUpperCase());

        if (servico == null) {
            throw new IllegalArgumentException("Provedor inválido. Use ALPHA ou BETA.");
        }

        return servico.localizarVeiculo(placa);
    }
}