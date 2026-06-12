package co.uniproge.application.dto;

import co.uniproge.domain.model.Avance;

import java.time.LocalDate;
import java.util.UUID;

public record AvanceResponse(
        UUID id,
        UUID proyectoId,
        String descripcion,
        LocalDate fechaRegistro,
        double porcentaje
) {
    public static AvanceResponse from(Avance avance) {
        return new AvanceResponse(
                avance.getId(),
                avance.getProyectoId(),
                avance.getDescripcion(),
                avance.getFechaRegistro(),
                avance.getPorcentaje()
        );
    }
}