package com.example.frotas.padrao.decorator;

public class NotificadorBasico implements Notificador {

    @Override
    public String enviar(String mensagem) {
        return "Notificação: " + mensagem;
    }
}