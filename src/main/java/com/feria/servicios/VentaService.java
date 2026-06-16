package com.feria.servicios;

import com.feria.dto.VentasProcesadas;
import com.feria.utils.Money;

public interface VentaService {
    void crearVenta(String idVenta,String empId,String prodNombre,int cantidad,double precio,String fecha);
    int cantidadVentas();
    VentasProcesadas procesarVentasPendientesYCobrar();
    Money calcularVentasTotales();
}
