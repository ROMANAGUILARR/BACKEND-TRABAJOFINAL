package com.DisenoProductos.EcoSolido.Config;

import com.DisenoProductos.EcoSolido.Controllers.CuadrillaController;
import com.DisenoProductos.EcoSolido.Controllers.IncidenciaController;
import com.DisenoProductos.EcoSolido.Controllers.UsuarioController;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprueba que los endpoints principales documentan en Swagger
 * sus respuestas de éxito y de error, no solo el 200.
 */
class DocumentacionRespuestasTest {

    private static Set<String> codigos(Class<?> controlador, String metodo) {
        Method m = Arrays.stream(controlador.getDeclaredMethods())
                .filter(x -> x.getName().equals(metodo))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No existe el método " + metodo));
        ApiResponses respuestas = m.getAnnotation(ApiResponses.class);
        assertNotNull(respuestas, metodo + " no documenta sus respuestas");
        return Arrays.stream(respuestas.value()).map(ApiResponse::responseCode).collect(Collectors.toSet());
    }

    @Test
    void registrarIncidenciaDocumentaExitoValidacionPermisoYDuplicado() {
        assertEquals(Set.of("200", "400", "403", "409"), codigos(IncidenciaController.class, "logroRegistrarIncidencia"));
    }

    @Test
    void asignarCuadrillaDocumentaSusErrores() {
        assertEquals(Set.of("200", "400", "403", "404", "409"), codigos(IncidenciaController.class, "asignarCuadrilla"));
    }

    @Test
    void iniciarSesionDocumentaCredencialesIncorrectas() {
        assertTrue(codigos(UsuarioController.class, "autenticarUsuario").containsAll(Set.of("200", "401")));
    }

    @Test
    void crearCuadrillaDocumentaNombreRepetido() {
        assertTrue(codigos(CuadrillaController.class, "crear").containsAll(Set.of("201", "409")));
    }
}
