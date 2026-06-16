package com.feria.dto;

import com.feria.utils.Money;

public class VentaProcesada {
    private String id;
    private Money monto;

    public VentaProcesada(String id, Money monto) {
        this.id = id;
        this.monto = monto;
    }

    public String getId() {
        return id;
    }

    public Money getMonto() {
        return monto;
    }


}
