package com.feria.servicios;

import com.feria.modelos.Emprendedor;
import com.feria.modelos.Producto;

import java.util.List;

public interface EmprendedorService {
    Emprendedor crearEmprendedorConProductos(String nombre,
                                             String id,
                                             String telefono,
                                             String email,
                                             String categoria,
                                             List<String>nombresProductos,
                                             List<Double> precios,
                                             List<Integer> stocks);
    Emprendedor crearEmprendedor(String nombre,
                                  String id,
                                  String telefono,
                                  String email,
                                  String categoria);
    int cantidadEmprendedores();
    int cantidadProductos();
    Producto venderProducto(String empId, String productNombre,int cantidad);
    int cantidadEmprendedoresConStockBajo();
    void agregarProducto(String empId,String nombre,double precio, int stock);
    List<Emprendedor> getAll();
    void eliminarProductoDeEmprendedor(String id,String nombre);
    void validarProducto(String empId,String productNombre, int cantidad);
}
