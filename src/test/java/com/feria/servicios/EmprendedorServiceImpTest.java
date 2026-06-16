package com.feria.servicios;

import com.feria.modelos.Emprendedor;
import com.feria.repositorios.EmprendedorRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmprendedorServiceImpTest {

    @Mock
    private EmprendedorRepositorio repositorio;
    @InjectMocks
    private EmprendedorServiceImp emprendedorServiceImp;

    @Test
    void deberiaCrearEmprendedorConProductosCorrectamente() {

        when(repositorio.existeId("123"))
                .thenReturn(false);

        List<String> nombres = List.of("Mate", "Termo");
        List<Double> precios = List.of(1000.0, 5000.0);
        List<Integer> stocks = List.of(10, 5);

        ArgumentCaptor<Emprendedor> captor =
                ArgumentCaptor.forClass(Emprendedor.class);


        Emprendedor resultado = emprendedorServiceImp.crearEmprendedorConProductos(
                "Juan",
                "123",
                "3447304520",
                "juaneldestronador@gmail.com",
                "artesania",
                nombres,
                precios,
                stocks
        );

        assertEquals("Juan", resultado.getNombre());
        assertEquals(2, resultado.sizeProductos());
        verify(repositorio).existeId("123");
        verify(repositorio).guardar(captor.capture());
        verifyNoMoreInteractions(repositorio);

        Emprendedor guardado = captor.getValue();
        assertEquals("Juan", guardado.getNombre());
        assertEquals(2, guardado.sizeProductos());
    }

    static Stream<Arguments> casosInvalidos() {
        return Stream.of(
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "3447304520",
                        "email-invalido",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)

                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "5",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "hola",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "artechania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "ARTECHANIA",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                ),
                Arguments.of(
                        "An",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                ),
                Arguments.of("Juan",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(-500.0),
                        List.of(10)

                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(-1)

                ),
                Arguments.of(
                        "Juan",
                        "EMP001",
                        "3447435020",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0, 10.0),
                        List.of(10)
                )

        );
    }

    @ParameterizedTest
    @MethodSource("casosInvalidos")
    void deberiaFallarConDatosInvalidos(
            String nombre,
            String id,
            String telefono,
            String email,
            String categoria,
            List<String> nombres,
            List<Double> precios,
            List<Integer> stocks
    ) {
        when(repositorio.existeId(id))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> emprendedorServiceImp.crearEmprendedorConProductos(
                        nombre, id, telefono, email, categoria,
                        nombres, precios, stocks
                )
        );
        verify(repositorio).existeId(id);
        verifyNoMoreInteractions(repositorio);
    }

    @Test
    void deberiaFallarConIdDuplicado(){

        when(repositorio.existeId("123"))
                .thenReturn(true);


        assertThrows(IllegalStateException.class,
                () -> emprendedorServiceImp.crearEmprendedorConProductos(
                        "Juan",
                        "123",
                        "3447304520",
                        "juaneldestronador@gmail.com",
                        "artesania",
                        List.of("Mate"),
                        List.of(500.0),
                        List.of(10)
                )
        );
        verify(repositorio,times(1)).existeId("123");
        verifyNoMoreInteractions(repositorio);
    }
}

