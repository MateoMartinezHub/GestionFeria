package com.feria.repositorios;

import com.feria.modelos.Emprendedor;

import java.util.List;
import java.util.Optional;

public interface EmprendedorRepositorio {
    void guardar(Emprendedor emprendedor);
    List<Emprendedor> getAll();
    int cantidad();
    Optional<Emprendedor> buscarEmprendedorPorId(String empId);
    int cantidadProductos();
    boolean existeId(String id);
}
