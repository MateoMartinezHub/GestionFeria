package com.feria.servicios;

import com.feria.modelos.Emprendedor;
import com.feria.modelos.Producto;
import com.feria.repositorios.EmprendedorRepositorio;
import com.feria.utils.Categoria;
import com.feria.utils.Email;
import com.feria.utils.Money;
import com.feria.utils.Telefono;
import java.util.List;

public class EmprendedorServiceImp implements EmprendedorService {
    private final EmprendedorRepositorio repositorio;

    public EmprendedorServiceImp(EmprendedorRepositorio repositorio){
        this.repositorio = repositorio;
    }

    @Override
    public List<Emprendedor> getAll(){
        return  repositorio.getAll();
    }

    @Override
    public Emprendedor crearEmprendedorConProductos(String nombre,
                                             String id,
                                             String telefono,
                                             String email,
                                             String categoria,
                                             List<String> nombresProductos,
                                             List<Double> precios,
                                             List<Integer> stocks){
        if (repositorio.existeId(id)) {
            throw new IllegalStateException("Ya existe un emprendedor con ese ID");
        }
        if (nombresProductos.size() != precios.size() || precios.size() != stocks.size()) {
            throw new IllegalArgumentException("Listas inconsistentes");
        }

        Emprendedor emprendedor = new Emprendedor(nombre,
                id,
                new Telefono(telefono),
                new Email(email),
                Categoria.fromString(categoria)
                );
        for (int i = 0; i < nombresProductos.size(); i++) {
            emprendedor.crearProducto(
                    nombresProductos.get(i),
                    new Money(precios.get(i)),
                    stocks.get(i)
            );
        }
        repositorio.guardar(emprendedor);
        return emprendedor;
    }
    @Override
    public  Emprendedor crearEmprendedor(String nombre,
                                  String id,
                                  String telefono,
                                  String email,
                                  String categoria){
        if (repositorio.existeId(id)) {
            throw new IllegalStateException("Ya existe un emprendedor con ese ID");
        }
        Emprendedor emprendedor =
                new Emprendedor(nombre,id,
                        new Telefono(telefono),
                        new Email(email),
                        Categoria.fromString(categoria));
        repositorio.guardar(emprendedor);
        return emprendedor;
    }

    @Override
    public void agregarProducto(String empId,String nombre,double precio, int stock){
        Emprendedor emprendedor =
                repositorio.buscarEmprendedorPorId(empId)
                        .orElseThrow(()->
                                new RuntimeException("Emprendedor no encontrado con id: "+empId));
        emprendedor.crearProducto(nombre,new Money(precio),stock);
    }


    @Override
    public int cantidadEmprendedores(){
        return repositorio.cantidad();
    }
    @Override
    public int cantidadProductos(){ return  repositorio.cantidadProductos(); }

    @Override
    public Producto venderProducto(String empId, String productNombre,int cantidad){
        Emprendedor emprendedor =
                repositorio.buscarEmprendedorPorId(empId)
                        .orElseThrow(()->
                                new RuntimeException("Emprendedor no encontrado con id: "+empId));
        return emprendedor.venderProducto(productNombre,cantidad);
    }

    @Override
    public void validarProducto(String empId,String productNombre, int cantidad){
        Emprendedor emprendedor =
                repositorio.buscarEmprendedorPorId(empId)
                        .orElseThrow(() ->
                                new RuntimeException("Emprendedor no encontrado"));

        Producto producto =
                emprendedor.encontrarProducto(productNombre);

        producto.validarStock(cantidad);
    }
    @Override
    public int cantidadEmprendedoresConStockBajo(){
        int total = 0;
        for (Emprendedor e : repositorio.getAll()) {
            if (e.tieneStockBajo()) {
                total++;
            }
        }

        return total;
    }

    @Override
    public void eliminarProductoDeEmprendedor(String id, String nombre){
        Emprendedor emprendedor = repositorio.buscarEmprendedorPorId(id).orElseThrow(()->
                new RuntimeException("Emprendedor no encontrado con id: "+ id));
        emprendedor.eliminarProducto(nombre);
        repositorio.guardar(emprendedor);
    }
}
