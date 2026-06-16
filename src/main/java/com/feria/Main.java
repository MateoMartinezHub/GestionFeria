package com.feria;

import com.feria.repositorios.EmprendedorRepositorio;
import com.feria.repositorios.EmprendedorRepositorioEnMemoria;
import com.feria.repositorios.VentaRepositorio;
import com.feria.repositorios.VentaRepositorioEnMemoria;
import com.feria.servicios.*;
import com.feria.servicios.reporte.*;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) {
        VentaRepositorio ventaRepositorio = new VentaRepositorioEnMemoria();
        VentaService ventaService = new VentaServiceImp(ventaRepositorio);
        EmprendedorRepositorio EmprendedorRepositorio = new EmprendedorRepositorioEnMemoria();
        EmprendedorService emprendedorService = new EmprendedorServiceImp(EmprendedorRepositorio);
        GestorFeria gestor = new GestorFeria(emprendedorService,ventaService);
        SalidaReporte salidaReporte = new SalidaConsola();

        gestor.registrarEmprendedorConProductos(
                "Ana", "E001", "3423456789", "ana@gmail.com", "comida",
                Arrays.asList("Empanadas", "Tortas", "Alfajores"),
                Arrays.asList(500.0, 1500.0, 300.0),
                Arrays.asList(50, 10, 100)
        );

        gestor.registrarEmprendedor("Carlos", "E002", "3423987654", "carlos@hotmail.com", "artesania");
        gestor.agregarProductoEmprendedor("E002","Collar", 2000.0, 5 );
        gestor.agregarProductoEmprendedor("E002","Pulsera", 800.0, 20  );

        gestor.registrarVenta("V001", "E001", "Empanadas", 11, 500.0, "2026-05-12");
        gestor.registrarVenta("V002", "E002", "Collar", 1, 2000.0, "2026-05-12");

        GeneradorReporte reportePorCategoria = new ReportePorCategoria(gestor.getAllEmprendedores(),"comida");
        salidaReporte.imprimir(reportePorCategoria.generar());

        gestor.procesarVentasPendientesYCobrar();

        GeneradorReporte reporteEjecutivo = new ReporteResumenEjecutivo(gestor.cantidadEmprendedores(),
                gestor.cantidadProductos(),
                gestor.cantidadVentas(),
                gestor.calcularVentasTotales(),
                gestor.cantidadEmprendedoresConStockBajo());
        salidaReporte.imprimir(reporteEjecutivo.generar());

        // System.out.println(gestor.emprendedores.get(0).mostrarInfoYValidar());*/
    }
}
