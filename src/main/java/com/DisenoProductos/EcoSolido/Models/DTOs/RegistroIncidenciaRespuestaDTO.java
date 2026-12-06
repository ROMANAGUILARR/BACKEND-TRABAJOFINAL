package com.DisenoProductos.EcoSolido.Models.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Forma de la respuesta de POST /incidencias/registrar.
 * Se usa solo para documentar la respuesta en Swagger.
 */
@Schema(name = "RegistroIncidenciaRespuesta", description = "Resultado de registrar una incidencia")
public record RegistroIncidenciaRespuestaDTO(
        @Schema(example = "Su incidencia ha sido registrada exitosamente...")
        String mensaje,
        @Schema(description = "Puntos sumados al ciudadano", example = "10")
        Integer puntosGanados,
        @Schema(description = "Insignias desbloqueadas con este registro")
        List<InsigniaNueva> nuevasInsignias) {

    @Schema(name = "InsigniaNueva")
    public record InsigniaNueva(
            @Schema(example = "Primer reporte") String nombre,
            @Schema(example = "Bono de S/20 en tu billetera digital para canjear en mercados locales.") String recompensa) {
    }
}
