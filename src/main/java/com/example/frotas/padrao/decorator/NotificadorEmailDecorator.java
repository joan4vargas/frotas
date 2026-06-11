package com.example.frotas.padrao.decorator;

public class NotificadorEmailDecorator implements Notificador {

    private final Notificador notificador;

    public NotificadorEmailDecorator(Notificador notificador) {
        this.notificador = notificador;
    }

    @Override
    public String enviar(String mensagem) {
        return notificador.enviar(mensagem) + " | Enviado também por e-mail fictício.";
    }
}