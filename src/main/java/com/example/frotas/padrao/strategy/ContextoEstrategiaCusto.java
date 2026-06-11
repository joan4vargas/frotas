package com.example.frotas.padrao.strategy;

import com.example.frotas.model.Rota;
import org.springframework.stereotype.Component;

@Component
public class ContextoEstrategiaCusto {

    private final EstrategiaCustoNormal normal;
    private final EstrategiaCustoUrgente urgente;

    public ContextoEstrategiaCusto(
            EstrategiaCustoNormal normal,
            EstrategiaCustoUrgente urgente
    ) {
        this.normal = normal;
        this.urgente = urgente;
    }

    public double calcular(String tipo, Rota rota) {
        if ("URGENTE".equalsIgnoreCase(tipo)) {
            return urgente.calcular(rota);
        }

        return normal.calcular(rota);
    }
}