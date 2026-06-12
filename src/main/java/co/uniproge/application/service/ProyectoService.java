package co.uniproge.application.service;

import co.uniproge.application.dto.ProyectoRequest;
import co.uniproge.application.dto.ProyectoResponse;
import co.uniproge.application.exception.ResourceNotFoundException;
import co.uniproge.application.port.input.ProyectoUseCase;
import co.uniproge.application.port.output.InvestigadorRepositoryPort;
import co.uniproge.application.port.output.ProyectoRepositoryPort;
import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.domain.model.Proyecto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProyectoService implements ProyectoUseCase {

    private final ProyectoRepositoryPort proyectoRepositoryPort;
    private final InvestigadorRepositoryPort investigadorRepositoryPort;

    public ProyectoService(ProyectoRepositoryPort proyectoRepositoryPort,
                           InvestigadorRepositoryPort investigadorRepositoryPort) {
        this.proyectoRepositoryPort = proyectoRepositoryPort;
        this.investigadorRepositoryPort = investigadorRepositoryPort;
    }

    @Override
    public ProyectoResponse crear(ProyectoRequest request) {
        Proyecto proyecto = Proyecto.nuevo(request.nombre(), request.descripcion(), request.fechaInicio(), request.fechaFinEstimada());
        return ProyectoResponse.from(proyectoRepositoryPort.save(proyecto));
    }

    @Override
    public List<ProyectoResponse> listar() {
        return proyectoRepositoryPort.findAll().stream().map(ProyectoResponse::from).toList();
    }

    @Override
    public List<ProyectoResponse> listarPorEstado(EstadoProyecto estado) {
        return proyectoRepositoryPort.findByEstado(estado).stream().map(ProyectoResponse::from).toList();
    }

    @Override
    public ProyectoResponse buscarPorId(UUID id) {
        return ProyectoResponse.from(obtenerProyecto(id));
    }

    @Override
    public ProyectoResponse actualizar(UUID id, ProyectoRequest request) {
        Proyecto proyecto = obtenerProyecto(id);
        proyecto.actualizar(request.nombre(), request.descripcion(), request.fechaInicio(), request.fechaFinEstimada(), request.estado());
        return ProyectoResponse.from(proyectoRepositoryPort.save(proyecto));
    }

    @Override
    public void eliminar(UUID id) {
        Proyecto proyecto = obtenerProyecto(id);
        proyecto.eliminar();
        proyectoRepositoryPort.save(proyecto);
    }

    @Override
    public ProyectoResponse asignarInvestigador(UUID proyectoId, UUID investigadorId) {
        Proyecto proyecto = obtenerProyecto(proyectoId);
        investigadorRepositoryPort.findById(investigadorId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el investigador con id " + investigadorId));
        proyecto.asignarInvestigador(investigadorId);
        return ProyectoResponse.from(proyectoRepositoryPort.save(proyecto));
    }

    private Proyecto obtenerProyecto(UUID id) {
        return proyectoRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el proyecto con id " + id));
    }
}