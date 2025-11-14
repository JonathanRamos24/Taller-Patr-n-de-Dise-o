package com.tienda.patrones.decorator;

public abstract class NotificadorDecorador implements INotificador {
    protected INotificador notificadorEnvuelto;

    public NotificadorDecorador(INotificador notificador) {
        this.notificadorEnvuelto = notificador;
    }

    @Override
    public void enviar(String mensaje) {
        notificadorEnvuelto.enviar(mensaje);
    }
}
