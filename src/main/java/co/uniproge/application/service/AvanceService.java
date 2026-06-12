package co.uniproge.application.service;

import co.uniproge.application.dto.AvanceRequest;
import co.uniproge.application.dto.AvanceResponse;
import co.uniproge.application.exception.ResourceNotFoundException;
import co.uniproge.application.port.input.AvanceUseCase;
import co.uniproge.application.port.output.AvanceRepositoryPort;
import co.uniproge.application.port.output.ProyectoRepositoryPort;
import co.uniproge.domain.model.Avance;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AvanceService implements AvanceUseCase {

    private final AvanceRepositoryPort avanceRepositoryPort;
    private final ProyectoRepositoryPort proyectoRepositoryPort;

    public AvanceService(AvanceRepositoryPort avanceRepositoryPort, ProyectoRepositoryPort proyectoRepositoryPort) {
        this.avanceRepositoryPort = avanceRepositoryPort;
        this.proyectoRepositoryPort = proyectoRepositoryPort;
    }

    @Override
    public AvanceResponse registrar(UUID proyectoId, AvanceRequest request) {
        proyectoRepositoryPort.findById(proyectoId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el proyecto con id " + proyectoId));
        return AvanceResponse.from(avanceRepositoryPort.save(Avance.nuevo(proyectoId, request.descripcion(), request.porcentaje())));
    }

    @Override
    public List<AvanceResponse> listarPorProyecto(UUID proyectoId) {
        return avanceRepositoryPort.findByProyectoId(proyectoId).stream().map(AvanceResponse::from).toList();
    }
}