package co.uniproge.application.port.input;

import co.uniproge.application.dto.InvestigadorRequest;
import co.uniproge.application.dto.InvestigadorResponse;

import java.util.List;
import java.util.UUID;

public interface InvestigadorUseCase {

    InvestigadorResponse crear(InvestigadorRequest request);

    List<InvestigadorResponse> listar();

    InvestigadorResponse buscarPorId(UUID id);
}