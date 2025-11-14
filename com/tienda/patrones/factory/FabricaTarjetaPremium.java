package com.tienda.patrones.factory;

public class FabricaTarjetaPremium implements IFabricaTarjetaCredito {
    @Override
    public ITarjetaCredito crearTarjeta() { return new TarjetaPremium(); }
}
