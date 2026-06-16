package com.feria.modelos.descuento;

import com.feria.utils.Money;

public interface DescuentoEstrategia {
    Money aplicarDescuento(Money total, int cantidad);
}
