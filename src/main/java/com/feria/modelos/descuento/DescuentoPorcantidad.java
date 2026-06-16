package com.feria.modelos.descuento;

import com.feria.utils.Money;

public class DescuentoPorcantidad implements DescuentoEstrategia{
    private int cantidad;
    private double porcentaje;
    public DescuentoPorcantidad(int cantidad ,double porcentaje){
        this.cantidad = cantidad;
        this.porcentaje=porcentaje;
    }
    @Override
    public Money aplicarDescuento(Money total, int cantidad) {
        return (cantidad > this.cantidad)? total.aplicarDescuento(porcentaje): total;
    }
}
