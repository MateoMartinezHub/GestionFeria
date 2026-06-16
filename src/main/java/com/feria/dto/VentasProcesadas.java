package com.feria.dto;

import com.feria.utils.Money;

import java.util.ArrayList;
import java.util.List;

public class VentasProcesadas {
    private List<VentaProcesada> ventasProcesadas;
    private Money montoTotal;

    public VentasProcesadas(){
        ventasProcesadas=new ArrayList<>();
        montoTotal = new Money();
    }

    public void agregar(String id, Money dinero){
        ventasProcesadas.add(new VentaProcesada(id,dinero));
        montoTotal=montoTotal.sumar(dinero);
    }

    public List<VentaProcesada> getVentasProcesadas() {
        return ventasProcesadas;
    }

    public Money getMontoTotal() {
        return montoTotal;
    }
}