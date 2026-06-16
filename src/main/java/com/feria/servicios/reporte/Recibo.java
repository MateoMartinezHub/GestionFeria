package com.feria.servicios.reporte;

import com.feria.dto.Reporte;
import com.feria.modelos.Venta;

public class Recibo implements GeneradorReporte{
    private final Venta venta;

    public Recibo(Venta venta){
        this.venta = venta;
    }
    @Override
    public Reporte generar(){
        String titulo = "=== RECIBO DE VENTA ===\n";
        String recibo = "Venta ID: " + venta.getIdVenta() + "\n";
        recibo += "Fecha: " + venta.getFecha().toString() + "\n";
        recibo += "Producto: " + venta.getProductoNombre() + "\n";
        recibo += "Cantidad: " + venta.getCantidad() + "\n";
        recibo += "Precio unitario: $" + venta.getPrecioUnitario().toString() + "\n";
        recibo += "Total con descuentos: $" + venta.calcularTotalConDescuento().toString() + "\n";
        recibo += "Pago: " + (venta.isPagoRealizado() ? "Realizado" : "Pendiente") + "\n";
        return new Reporte(titulo,recibo);
    }
}
