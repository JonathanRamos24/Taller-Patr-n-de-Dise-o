package com.tienda.patrones.decorator;

public class TelegramDecorador extends NotificadorDecorador {
    public TelegramDecorador(INotificador notificador) { super(notificador); }
    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("  -> (Adicional) por Telegram: " + mensaje);
    }
}
