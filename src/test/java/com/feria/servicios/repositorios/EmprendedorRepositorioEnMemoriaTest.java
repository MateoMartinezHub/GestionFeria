package com.feria.servicios.repositorios;

import com.feria.modelos.Emprendedor;
import com.feria.repositorios.EmprendedorRepositorioEnMemoria;
import com.feria.utils.Categoria;
import com.feria.utils.Email;
import com.feria.utils.Money;
import com.feria.utils.Telefono;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class EmprendedorRepositorioEnMemoriaTest {

    private EmprendedorRepositorioEnMemoria emprendedorRepositorio;

    @BeforeEach
    void setUp() {
        emprendedorRepositorio = new EmprendedorRepositorioEnMemoria();
    }

    Emprendedor crear(String id) {
        return new Emprendedor(
                "Rodolfo",
                id,
                new Telefono("3447403955"),
                new Email("rodolfodelReal@profedeprogramacion.com"),
                Categoria.fromString("artesania")
        );
    }

    @Test
    void debeEstarVacioAlInicio() {
        assertEquals(0, emprendedorRepositorio.cantidad());
    }

    @Test
    void guardarDebeAgregarEmprendedorYRecuperar() {
        String id = "EMP001";
        emprendedorRepositorio.guardar(crear(id));

        Optional<Emprendedor> recuperado = emprendedorRepositorio.buscarEmprendedorPorId(id);

        assertAll(
                () -> assertTrue(emprendedorRepositorio.existeId(id)),
                () -> assertTrue(recuperado.isPresent()),
                () -> assertEquals("Rodolfo", recuperado.get().getNombre())
        );
    }

    @Test
    void guardarDebeHacerUpdate() {
        emprendedorRepositorio.guardar(crear("EMP001"));
        emprendedorRepositorio.guardar(crear("EMP001"));

        assertEquals(1, emprendedorRepositorio.cantidad());
    }
    @Test
    void debeReemplazarEmprendedorCompleto() {
        Emprendedor e1 = crear("E001");
        Emprendedor e2 = crear("E001");

        e1.crearProducto("A", new Money(100), 1);
        e2.crearProducto("B", new Money(200), 2);

        emprendedorRepositorio.guardar(e1);
        emprendedorRepositorio.guardar(e2);

        Optional<Emprendedor> guardado =
                emprendedorRepositorio.buscarEmprendedorPorId("E001");

        assertAll(
                () -> assertEquals(1, emprendedorRepositorio.cantidad()),
                () -> assertTrue(guardado.isPresent()),
                () -> assertEquals(1, guardado.get().sizeProductos()),
                () -> assertEquals("B", guardado.get().encontrarProducto("B").getNombre())
        );
    }

    @Test
    void getAllDebeDevolverCopiaInmutable() {
        emprendedorRepositorio.guardar(crear("EMP001"));
        var lista = emprendedorRepositorio.getAll();

        assertEquals(1, lista.size());
        assertThrows(UnsupportedOperationException.class,
                () -> lista.add(crear("E002")));
    }

    @Test
    void buscarConNullDebeSerEmpty() {
        assertTrue(emprendedorRepositorio.buscarEmprendedorPorId(null).isEmpty());
    }

    @Test
    void cantidadProductosDebeSumarTodosLosEmprendedores() {
        Emprendedor e1 = crear("E001");
        e1.crearProducto("Mate", new Money(100), 2);
        e1.crearProducto("Termo", new Money(200), 3);
        Emprendedor e2 = crear("E002");
        e2.crearProducto("Termo", new Money(200), 3);
        emprendedorRepositorio.guardar(e1);
        emprendedorRepositorio.guardar(e2);

        assertEquals(3, emprendedorRepositorio.cantidadProductos());
    }
}
