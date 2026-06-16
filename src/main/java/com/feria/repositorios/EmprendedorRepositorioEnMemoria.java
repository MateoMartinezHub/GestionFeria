package com.feria.repositorios;

import com.feria.modelos.Emprendedor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmprendedorRepositorioEnMemoria implements EmprendedorRepositorio {

    private final List<Emprendedor> emprendedores = new ArrayList<>();

    @Override
    public void guardar(Emprendedor emprendedor) {
        emprendedores.removeIf(x -> x.getId().equals(emprendedor.getId()));
        emprendedores.add(emprendedor);
    }
    @Override
    public boolean existeId(String id){
        return emprendedores.stream()
                .anyMatch(e -> e.getId().equals(id));
    }

    @Override
    public List<Emprendedor> getAll() {
        return List.copyOf(emprendedores);
    }

    @Override
    public int cantidad() {
        return emprendedores.size();
    }

    @Override
    public Optional<Emprendedor> buscarEmprendedorPorId(String empId){
        if (empId == null) {
            return Optional.empty();
        }
        return emprendedores.stream()
                .filter(e -> empId.equals(e.getId()))
                .findFirst();
    }

    @Override
    public int cantidadProductos(){
        return emprendedores.stream()
                .mapToInt(Emprendedor::sizeProductos)
                .sum();
    }
}
