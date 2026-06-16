package com.feria.repositorios;
import com.feria.modelos.Venta;
import java.util.ArrayList;
import java.util.List;

public class VentaRepositorioEnMemoria implements VentaRepositorio {
    private final List<Venta> ventas = new ArrayList<>();

    @Override
    public void guardar(Venta venta) {
        ventas.add(venta);
    }

    @Override
    public List<Venta> getAll() {
        return List.copyOf(ventas);
    }

    @Override
    public int cantidad() {
        return ventas.size();
    }
}
