package com.feria.servicios.reporte;

import com.feria.modelos.Emprendedor;
import com.feria.dto.Reporte;
import com.feria.utils.Categoria;

import java.util.List;

public class ReportePorCategoria implements GeneradorReporte {
    private final List<Emprendedor> emprendedores;
    private final String categoria;

    public ReportePorCategoria(List<Emprendedor> emprendedores, String categoria){
        this.emprendedores = emprendedores;
        this.categoria= categoria;
    }
    public Reporte generar() {
        String titulo = "=== REPORTE DE EMPRENDEDORES - CATEGORÍA: " + categoria + " ===\n";
        StringBuilder contenido = new StringBuilder();
        Categoria cat = Categoria.fromString(categoria);
        for (Emprendedor e : emprendedores) {
            if (e.getCategoria().equals(cat)) {
                contenido.append(e.mostrarInfo());
                contenido.append("---\n");
            }
        }

        return new Reporte(titulo,contenido.toString());
    }
}
