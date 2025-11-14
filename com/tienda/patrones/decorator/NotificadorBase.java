package com.tienda.patrones.decorator;

public class NotificadorBase implements INotificador {
    @Override
    public void enviar(String mensaje) {
        System.out.println("ENVIANDO (OBLIGATORIO):");
        System.out.println("  -> por SMS: " + mensaje);
        System.out.println("  -> por Correo: " + mensaje);
    }
}
