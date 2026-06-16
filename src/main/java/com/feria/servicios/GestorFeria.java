package com.feria.servicios;

import com.feria.dto.VentaProcesada;
import com.feria.dto.VentasProcesadas;
import com.feria.modelos.Emprendedor;
import com.feria.modelos.Producto;
import com.feria.utils.Money;
import java.util.List;

public class GestorFeria {

    private final EmprendedorService emprendedorService;
    private final VentaService ventaService;

    public GestorFeria(EmprendedorService emprendedorService,
                       VentaService ventaService) {
        this.emprendedorService=emprendedorService;
        this.ventaService=ventaService;
    }

    public void registrarEmprendedorConProductos(String nombre,
                                                 String id,
                                                 String telefono,
                                                 String email,
                                                 String categoria,
                                                 List<String> nombresProductos,
                                                 List<Double> precios,
                                                 List<Integer> stocks) {
        try{
            registrarEmprendedorConProductosInterno(nombre,id,telefono,email,
                    categoria,nombresProductos,precios,stocks);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
    private void registrarEmprendedorConProductosInterno(String nombre,
                                                        String id,
                                                        String telefono,
                                                        String email,
                                                        String categoria,
                                                        List<String> nombresProductos,
                                                        List<Double> precios,
                                                        List<Integer> stocks) {
        Emprendedor emprendedor = emprendedorService.crearEmprendedorConProductos(nombre,
                id, telefono, email, categoria, nombresProductos,
                precios, stocks);
        System.out.println("Emprendedor registrado: "+ emprendedor.getNombre()  +
                " con " + nombresProductos.size() + " productos");
    }
    public void registrarEmprendedor(String nombre,String id,String telefono,
                                     String email, String categoria){
        try{
        Emprendedor emprendedor =emprendedorService.crearEmprendedor(nombre,id,telefono,email,categoria);
        System.out.println("Emprendedor registrado: "+ emprendedor.getNombre()  +
                " sin productos");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void agregarProductoEmprendedor(String empId,String nombre, double precio, int stock){
        emprendedorService.agregarProducto(empId,nombre,precio,stock);
    }

    public void registrarVenta(String idVenta,
                               String empId,
                               String prodNombre,
                               int cantidad,
                               double precio,
                               String fecha){
        try{
            registrarVentaInterno(idVenta,empId,prodNombre,cantidad,precio,fecha);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private void registrarVentaInterno(String idVenta,
                               String empId,
                               String prodNombre,
                               int cantidad,
                               double precio,
                               String fecha) {
        emprendedorService.validarProducto(empId,prodNombre,cantidad);
        ventaService.crearVenta(idVenta,empId,prodNombre,cantidad,precio,fecha);
        Producto producto = emprendedorService.venderProducto(empId,prodNombre,cantidad);
        System.out.println("Venta registrada. Nuevo stock: " + producto.getStock());
    }

    public int cantidadEmprendedoresConStockBajo() {
        return emprendedorService.cantidadEmprendedoresConStockBajo();
    }

    public List<Emprendedor> getAllEmprendedores(){
        return  emprendedorService.getAll();
    }

    public void procesarVentasPendientesYCobrar() {
        VentasProcesadas totalRecaudado = ventaService.procesarVentasPendientesYCobrar();

        for (VentaProcesada v: totalRecaudado.getVentasProcesadas()){
            System.out.println("Cobrada venta " + v.getId() + " por " + v.getMonto().toString());
        }
        System.out.println("Total recaudado: " + totalRecaudado.getMontoTotal().toString());
    }

    public Money calcularVentasTotales() {
        return ventaService.calcularVentasTotales();
    }

    public int cantidadEmprendedores() {
        return emprendedorService.cantidadEmprendedores();
    }

    public int cantidadProductos() {
        return emprendedorService.cantidadProductos();
    }

    public int cantidadVentas() {
        return ventaService.cantidadVentas();
    }
}
