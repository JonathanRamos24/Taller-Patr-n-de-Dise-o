package com.tienda.patrones.factory;

public class TarjetaBasica implements ITarjetaCredito {
    @Override
    public String obtenerTipoTarjeta() { return "Básica"; }
    @Override
    public double obtenerLimiteCredito() { return 2000.00; }
    @Override
    public double obtenerCostoAnual() { return 50.00; }
}
