package co.uniproge.application.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AvanceRequest(
        @NotBlank String descripcion,
        @NotNull @Min(0) @Max(100) Double porcentaje
) {
}