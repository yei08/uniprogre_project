package co.uniproge.application.port.input;

import co.uniproge.application.dto.ProyectoRequest;
import co.uniproge.application.dto.ProyectoResponse;
import co.uniproge.domain.model.EstadoProyecto;

import java.util.List;
import java.util.UUID;

public interface ProyectoUseCase {

    ProyectoResponse crear(ProyectoRequest request);

    List<ProyectoResponse> listar();

    List<ProyectoResponse> listarPorEstado(EstadoProyecto estado);

    ProyectoResponse buscarPorId(UUID id);

    ProyectoResponse actualizar(UUID id, ProyectoRequest request);

    void eliminar(UUID id);

    ProyectoResponse asignarInvestigador(UUID proyectoId, UUID investigadorId);
}