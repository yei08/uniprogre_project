package co.uniproge.application.service;

import co.uniproge.application.dto.InvestigadorRequest;
import co.uniproge.application.dto.InvestigadorResponse;
import co.uniproge.application.exception.ResourceNotFoundException;
import co.uniproge.application.port.input.InvestigadorUseCase;
import co.uniproge.application.port.output.InvestigadorRepositoryPort;
import co.uniproge.domain.model.Investigador;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InvestigadorService implements InvestigadorUseCase {

    private final InvestigadorRepositoryPort investigadorRepositoryPort;

    public InvestigadorService(InvestigadorRepositoryPort investigadorRepositoryPort) {
        this.investigadorRepositoryPort = investigadorRepositoryPort;
    }

    @Override
    public InvestigadorResponse crear(InvestigadorRequest request) {
        return InvestigadorResponse.from(investigadorRepositoryPort.save(
                Investigador.nuevo(request.nombre(), request.cedula(), request.correo(), request.rol())));
    }

    @Override
    public List<InvestigadorResponse> listar() {
        return investigadorRepositoryPort.findAll().stream().map(InvestigadorResponse::from).toList();
    }

    @Override
    public InvestigadorResponse buscarPorId(UUID id) {
        return InvestigadorResponse.from(investigadorRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el investigador con id " + id)));
    }
}