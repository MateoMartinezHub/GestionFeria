package com.feria.modelos;

import com.feria.modelos.descuento.DescuentoEstrategia;

import com.feria.utils.Money;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venta {

    private String idVenta;
    private String emprendedorId;
    private String productoNombre;
    private int cantidad;
    private Money precioUnitario;
    private LocalDate fecha;
    private boolean pagoRealizado;
    private DescuentoEstrategia descuento;

    public Venta(String idVenta, String empId, String prodNombre, int cant,
                 Money precioUnit, LocalDate fecha, DescuentoEstrategia descuento) {
        this.idVenta = idVenta;
        this.emprendedorId = empId;
        this.productoNombre = prodNombre;
        this.cantidad = cant;
        this.precioUnitario = precioUnit;
        this.fecha = fecha;
        this.pagoRealizado = false;
        this.descuento = descuento;
    }

    public Money calcularTotalConDescuento() {
        Money total = precioUnitario.multiplicar(cantidad);
        return descuento.aplicarDescuento(total,cantidad);
    }

    public void registrarPago() {
        this.pagoRealizado = true;
    }

    public String getIdVenta(){return idVenta;}


    public boolean isPagoRealizado(){return pagoRealizado;}

    public String getProductoNombre() {
        return productoNombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Money getPrecioUnitario() {
        return precioUnitario;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
