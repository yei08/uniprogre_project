package co.uniproge.application.dto;

import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.domain.model.Proyecto;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public record ProyectoResponse(
        UUID id,
        String nombre,
        String descripcion,
        LocalDate fechaInicio,
        LocalDate fechaFinEstimada,
        EstadoProyecto estado,
        boolean activo,
        Set<UUID> investigadorIds
) {
    public static ProyectoResponse from(Proyecto proyecto) {
        return new ProyectoResponse(
                proyecto.getId(),
                proyecto.getNombre(),
                proyecto.getDescripcion(),
                proyecto.getFechaInicio(),
                proyecto.getFechaFinEstimada(),
                proyecto.getEstado(),
                proyecto.isActivo(),
                proyecto.getInvestigadorIds()
        );
    }
}