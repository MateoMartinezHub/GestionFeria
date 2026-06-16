package com.feria.modelos.descuento;

import com.feria.utils.Money;

public class DescuentoPorMonto implements DescuentoEstrategia {
    private Money monto;
    private double porcentaje;
    public DescuentoPorMonto(double monto ,double porcentaje){
        this.monto = new Money(monto);
        this.porcentaje=porcentaje;
    }
    @Override
    public Money aplicarDescuento(Money total, int cantidad) {
        return total.esMayor(monto)? total.aplicarDescuento(porcentaje): total;
    }
}
