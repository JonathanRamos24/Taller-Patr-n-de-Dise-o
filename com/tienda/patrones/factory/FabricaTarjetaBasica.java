package com.tienda.patrones.factory;

public class FabricaTarjetaBasica implements IFabricaTarjetaCredito {
    @Override
    public ITarjetaCredito crearTarjeta() { return new TarjetaBasica(); }
}
