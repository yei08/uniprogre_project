package co.uniproge.application.port.output;

import co.uniproge.domain.model.Investigador;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.lang.NonNull;

public interface InvestigadorRepositoryPort {

    Investigador save(Investigador investigador);

    Optional<Investigador> findById(@NonNull UUID id);

    List<Investigador> findAll();
}