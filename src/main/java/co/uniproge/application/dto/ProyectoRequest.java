package co.uniproge.application.dto;

import co.uniproge.domain.model.EstadoProyecto;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ProyectoRequest(
        @NotBlank String nombre,
        String descripcion,
        @NotNull LocalDate fechaInicio,
        @FutureOrPresent LocalDate fechaFinEstimada,
        EstadoProyecto estado
) {
}