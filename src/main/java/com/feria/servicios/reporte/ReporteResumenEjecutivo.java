package com.feria.servicios.reporte;

import com.feria.dto.Reporte;
import com.feria.utils.Money;

public class ReporteResumenEjecutivo implements GeneradorReporte {
    private final int cantidadEmprendedores;
    private final int cantidadProductos;
    private final int cantidadVentas;
    private final Money ventasTotales;
    private final int emprendedoresStockBajo;

    public ReporteResumenEjecutivo( int cantidadEmprendedores,
                                    int cantidadProductos,
                                    int cantidadVentas,
                                    Money ventasTotales,
                                    int emprendedoresStockBajo){
        this.cantidadEmprendedores = cantidadEmprendedores;
        this.cantidadProductos = cantidadProductos;
        this.cantidadVentas = cantidadVentas;
        this.ventasTotales = ventasTotales;
        this.emprendedoresStockBajo = emprendedoresStockBajo;
    }

    public Reporte generar() {
        String titulo = "========== RESUMEN EJECUTIVO ==========";
        String conteido = "Total emprendedores: " +
                cantidadEmprendedores +
                "\n" +
                "Total productos: " +
                cantidadProductos +
                "\n" +
                "Total ventas: " +
                cantidadVentas +
                "\n" +
                "Total facturado: " +
                ventasTotales.toString() +
                "\n" +
                "Emprendedores con stock bajo: " +
                emprendedoresStockBajo +
                "\n";

        return new Reporte(titulo, conteido);
    }
}
