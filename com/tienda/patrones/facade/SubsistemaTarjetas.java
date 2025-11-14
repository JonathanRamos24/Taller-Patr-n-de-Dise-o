package com.tienda.patrones.facade;

public class SubsistemaTarjetas {
    public boolean verificarBuroCredito(String datosCliente) {
        System.out.println("FACADE: Verificando buró de crédito para " + datosCliente);
        return true;
    }
    public void crearTarjetaLogica(String datosCliente) {
        System.out.println("FACADE: Creando tarjeta en sistema antiguo para " + datosCliente);
    }
}
