package com.feria.repositorios;

import com.feria.modelos.Venta;

import java.util.List;

public interface VentaRepositorio {
    void guardar(Venta venta);
    List<Venta> getAll();
    int cantidad();

}
