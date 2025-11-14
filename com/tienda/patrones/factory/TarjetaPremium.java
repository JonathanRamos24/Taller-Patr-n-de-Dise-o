package com.tienda.patrones.factory;

public class TarjetaPremium implements ITarjetaCredito {
    @Override
    public String obtenerTipoTarjeta() { return "Premium"; }
    @Override
    public double obtenerLimiteCredito() { return 10000.00; }
    @Override
    public double obtenerCostoAnual() { return 150.00; }
}
