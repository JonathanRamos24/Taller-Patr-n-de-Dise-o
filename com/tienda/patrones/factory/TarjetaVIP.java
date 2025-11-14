package com.tienda.patrones.factory;

public class TarjetaVIP implements ITarjetaCredito {
    @Override
    public String obtenerTipoTarjeta() { return "VIP"; }
    @Override
    public double obtenerLimiteCredito() { return 50000.00; }
    @Override
    public double obtenerCostoAnual() { return 300.00; }
}
