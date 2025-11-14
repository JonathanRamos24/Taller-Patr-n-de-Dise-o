package com.tienda.patrones.factory;

public interface ITarjetaCredito {
    String obtenerTipoTarjeta();
    double obtenerLimiteCredito();
    double obtenerCostoAnual();
}
