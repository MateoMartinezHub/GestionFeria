package com.feria.modelos.descuento;

import com.feria.utils.Money;

import java.util.ArrayList;
import java.util.List;

public class DescuentoCompuesto implements DescuentoEstrategia{
    private List<DescuentoEstrategia> descuentos;

    public DescuentoCompuesto(List<DescuentoEstrategia> descuentos) {
        this.descuentos = (descuentos == null)
                ? new ArrayList<>()
                : new ArrayList<>(descuentos);
    }
    @Override
    public Money aplicarDescuento(Money total, int cantidad) {
        Money resultado = total;
        for (DescuentoEstrategia d : descuentos) {
            resultado = d.aplicarDescuento(resultado, cantidad);
        }
        return resultado;
    }
}
