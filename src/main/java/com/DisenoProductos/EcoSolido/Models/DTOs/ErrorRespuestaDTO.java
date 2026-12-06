package com.DisenoProductos.EcoSolido.Models.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Formato de los errores que devuelve GlobalExceptionHandler.
 * Se usa solo para documentar las respuestas de error en Swagger.
 */
@Schema(name = "ErrorRespuesta", description = "Error devuelto por la API")
public record ErrorRespuestaDTO(
        @Schema(description = "Tipo de error", example = "Conflicto")
        String error,
        @Schema(description = "Detalle para mostrar al usuario",
                example = "La cuadrilla \"CUADRILLA NUM 1\" está ocupada: ya tiene 3 incidencias en curso.")
        String message) {
}
