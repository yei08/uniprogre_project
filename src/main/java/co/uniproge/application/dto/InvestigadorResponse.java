package co.uniproge.application.dto;

import co.uniproge.domain.model.Investigador;
import co.uniproge.domain.model.RolInvestigador;

import java.util.UUID;

public record InvestigadorResponse(
        UUID id,
        String nombre,
        String cedula,
        String correo,
        RolInvestigador rol
) {
    public static InvestigadorResponse from(Investigador investigador) {
        return new InvestigadorResponse(
                investigador.getId(),
                investigador.getNombre(),
                investigador.getCedula(),
                investigador.getCorreo(),
                investigador.getRol()
        );
    }
}