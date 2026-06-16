package com.feria.servicios;

import com.feria.dto.VentasProcesadas;
import com.feria.modelos.Venta;
import com.feria.modelos.descuento.DescuentoCompuesto;
import com.feria.modelos.descuento.DescuentoEstrategia;
import com.feria.modelos.descuento.DescuentoPorMonto;
import com.feria.modelos.descuento.DescuentoPorcantidad;
import com.feria.repositorios.VentaRepositorio;
import com.feria.utils.Money;

import java.time.LocalDate;
import java.util.List;

public class VentaServiceImp implements VentaService {

    private final VentaRepositorio repositorio;

    public VentaServiceImp(VentaRepositorio repositorio){
        this.repositorio= repositorio;
    }
    @Override
    public void crearVenta(String idVenta,
                           String empId,
                           String prodNombre,
                           int cantidad,
                           double precio,
                           String fecha){
        List<DescuentoEstrategia> reglas = List.of
                (new DescuentoPorcantidad(10,0.1),
                new DescuentoPorMonto(5000.0,0.05));
        DescuentoEstrategia descuento = new DescuentoCompuesto(reglas);
        Venta venta = new Venta(idVenta,empId,prodNombre,cantidad,
                new Money(precio), LocalDate.parse(fecha),descuento
                );
        repositorio.guardar(venta);
    }
    @Override
    public VentasProcesadas procesarVentasPendientesYCobrar(){
        List<Venta> copia = repositorio.getAll();
        VentasProcesadas ventasProcesadas = new VentasProcesadas();
        for (Venta v : copia) {
            if (!v.isPagoRealizado()) {
                v.registrarPago();
                Money monto = v.calcularTotalConDescuento();
                ventasProcesadas.agregar(v.getIdVenta(),monto);
            }
        }
        return ventasProcesadas;
    }
    @Override
    public Money calcularVentasTotales() {
        Money total = new Money();
        List<Venta> copia = repositorio.getAll();
        for (Venta v : copia) {
            total = total.sumar(v.calcularTotalConDescuento());
        }
        return total;
    }

    @Override
    public int cantidadVentas(){
        return repositorio.cantidad();
    }
}
