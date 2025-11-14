package com.tienda.patrones.facade;

public class SubsistemaNotificaciones {
    public void conectarSMSService() {
        System.out.println("FACADE: Conectando a servicio SMS...");
    }
    public void enviarEmailBienvenida(String datosCliente) {
        System.out.println("FACADE: Enviando email de bienvenida a " + datosCliente);
    }
}
