package com.tienda.patrones.factory;

public class FabricaTarjetaVIP implements IFabricaTarjetaCredito {
    @Override
    public ITarjetaCredito crearTarjeta() { return new TarjetaVIP(); }
}
