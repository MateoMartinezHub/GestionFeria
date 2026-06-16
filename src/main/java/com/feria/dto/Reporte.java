package com.feria.dto;

public class Reporte {
    private final String titulo;
    private final String contenido;

    public Reporte(String titulo, String contenido){
        this.titulo = titulo;
        this.contenido = contenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }
}
