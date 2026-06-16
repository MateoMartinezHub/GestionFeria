package com.feria.servicios.reporte;

import com.feria.dto.Reporte;

public class SalidaConsola implements SalidaReporte{
    @Override
    public void imprimir(Reporte reporte){
        System.out.println(reporte.getTitulo()+"\n"+reporte.getContenido());
    }
}
