package com.tienda.patrones.facade;

public class TiendaFacade {
    private SubsistemaTarjetas sistemaTarjetas;
    private SubsistemaPagos sistemaPagos;
    private SubsistemaNotificaciones sistemaNotis;

    public TiendaFacade() {
        sistemaTarjetas = new SubsistemaTarjetas();
        sistemaPagos = new SubsistemaPagos();
        sistemaNotis = new SubsistemaNotificaciones();
    }

    public boolean gestionarAfiliacionCliente(String datosCliente) {
        System.out.println("\n--- Iniciando Proceso de Afiliación (via Facade) ---");
        boolean verificado = sistemaTarjetas.verificarBuroCredito(datosCliente);
        if (!verificado) {
            System.out.println("Afiliación Rechazada: No pasó buró de crédito.");
            return false;
        }
        sistemaPagos.conectarGatewayPago();
        sistemaPagos.registrarPagoDBAntigua();
        sistemaTarjetas.crearTarjetaLogica(datosCliente);
        sistemaNotis.conectarSMSService();
        sistemaNotis.enviarEmailBienvenida(datosCliente);
        System.out.println("--- Proceso de Afiliación Terminado ---");
        return true;
    }
}
