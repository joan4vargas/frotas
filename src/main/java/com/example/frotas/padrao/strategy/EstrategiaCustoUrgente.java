package com.example.frotas.padrao.strategy;

import com.example.frotas.model.Rota;
import org.springframework.stereotype.Component;

@Component
public class EstrategiaCustoUrgente implements EstrategiaCusto {

    @Override
    public double calcular(Rota rota) {
        return rota.getDistanciaKm() * 5.00;
    }
}