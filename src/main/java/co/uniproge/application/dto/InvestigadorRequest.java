package co.uniproge.application.dto;

import co.uniproge.domain.model.RolInvestigador;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InvestigadorRequest(
        @NotBlank String nombre,
        @NotBlank String cedula,
        @Email @NotBlank String correo,
        @NotNull RolInvestigador rol
) {
}