package com.example.frotas.evento;

import com.example.frotas.padrao.decorator.Notificador;
import com.example.frotas.padrao.decorator.NotificadorBasico;
import com.example.frotas.padrao.decorator.NotificadorEmailDecorator;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ViagemCriadaListener {

    @EventListener
    public void aoCriarViagem(ViagemCriadaEvento evento) {
        Notificador notificador =
                new NotificadorEmailDecorator(new NotificadorBasico());

        String resultado = notificador.enviar(
                "Viagem criada para o veículo "
                        + evento.placa()
                        + " com motorista "
                        + evento.motorista()
        );

        System.out.println("[EVENTO INTERNO] " + resultado);
    }
}