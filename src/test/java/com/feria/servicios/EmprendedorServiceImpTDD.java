package com.feria.servicios;

import com.feria.modelos.Emprendedor;
import com.feria.repositorios.EmprendedorRepositorio;
import com.feria.utils.Categoria;
import com.feria.utils.Email;
import com.feria.utils.Money;
import com.feria.utils.Telefono;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmprendedorServiceImpTDD {
    @Mock
    private EmprendedorRepositorio repositorio;
    @InjectMocks
    private EmprendedorServiceImp emprendedorServiceImp;

    @Test
    void deberiaEliminarProductoDeEmprendedor(){
        Emprendedor emprendedor = new Emprendedor(
                "Juan",
                "EMP001",
                new Telefono("3447304520"),
                new Email("juaneldestronador@gmail.com"),
                Categoria.fromString("artesania")
        );
        emprendedor.crearProducto("Mate", new Money(1000.0), 10);
        emprendedor.crearProducto("Termo", new Money(5000.0), 5);

        when(repositorio.buscarEmprendedorPorId("EMP001"))
                .thenReturn(Optional.of(emprendedor));

        emprendedorServiceImp.eliminarProductoDeEmprendedor("EMP001","Mate");


        ArgumentCaptor<Emprendedor> captor =
                ArgumentCaptor.forClass(Emprendedor.class);

        verify(repositorio).buscarEmprendedorPorId("EMP001");
        verify(repositorio).guardar(captor.capture());
        verifyNoMoreInteractions(repositorio);

        Emprendedor guardado = captor.getValue();
        assertEquals(1, guardado.sizeProductos());
    }

    @Test
    void deberiaFallarConEmprendedorNoExiste(){
        String id = "EMP001";
        String nombre = "Mate";

        when(repositorio.buscarEmprendedorPorId(id))
                .thenReturn(Optional.empty());
        assertThrows(RuntimeException.class,
                () -> emprendedorServiceImp.eliminarProductoDeEmprendedor(
                        id,nombre
                )
        );
        verify(repositorio).buscarEmprendedorPorId(id);
        verifyNoMoreInteractions(repositorio);
    }
    @Test
    void deberiaFallarConProductoNoExiste(){
        String id = "EMP001";
        String nombre = "Yerba";
        Emprendedor emprendedor = new Emprendedor(
                "Juan",
                id,
                new Telefono("3447304520"),
                new Email("juaneldestronador@gmail.com"),
                Categoria.fromString("artesania")
        );
        emprendedor.crearProducto("Mate", new Money(1000.0), 10);
        emprendedor.crearProducto("Termo", new Money(5000.0), 5);

        when(repositorio.buscarEmprendedorPorId(id))
                .thenReturn(Optional.of(emprendedor));

        assertThrows(RuntimeException.class,
                () -> emprendedorServiceImp.eliminarProductoDeEmprendedor(
                        id,nombre
                )
        );

        verify(repositorio).buscarEmprendedorPorId(id);
        verifyNoMoreInteractions(repositorio);
    }

}
