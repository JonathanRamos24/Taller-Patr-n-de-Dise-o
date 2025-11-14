package com.tienda.patrones.facade;

public class SubsistemaPagos {
    public void conectarGatewayPago() {
        System.out.println("FACADE: Conectando al Gateway de Pagos...");
    }
    public void registrarPagoDBAntigua() {
        System.out.println("FACADE: Registrando pago en base de datos antigua...");
    }
}
