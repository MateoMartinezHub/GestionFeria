package com.feria.utils;

public enum Categoria {
    COMIDA("Comida"),
    ARTESANIA("Artesania"),
    TECNOLOGIA("Tecnologia"),
    ROPA("Ropa");

    private final String texto;

    Categoria(String texto){
        this.texto= texto;
    }

    public static Categoria fromString(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoría vacía");
        }
        return Categoria.valueOf(categoria.trim().toUpperCase());
    }

    public String getTexto(){
        return texto;
    }
}
