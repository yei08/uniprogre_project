package co.uniproge.application.port.input;

import co.uniproge.application.dto.AvanceRequest;
import co.uniproge.application.dto.AvanceResponse;

import java.util.List;
import java.util.UUID;

public interface AvanceUseCase {

    AvanceResponse registrar(UUID proyectoId, AvanceRequest request);

    List<AvanceResponse> listarPorProyecto(UUID proyectoId);
}