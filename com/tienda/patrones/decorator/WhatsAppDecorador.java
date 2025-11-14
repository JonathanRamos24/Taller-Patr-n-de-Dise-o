package com.tienda.patrones.decorator;

public class WhatsAppDecorador extends NotificadorDecorador {
    public WhatsAppDecorador(INotificador notificador) { super(notificador); }
    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("  -> (Adicional) por WhatsApp: " + mensaje);
    }
}
