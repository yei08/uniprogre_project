package co.uniproge.application.port.output;

import co.uniproge.domain.model.Avance;

import java.util.List;
import java.util.UUID;

public interface AvanceRepositoryPort {

    Avance save(Avance avance);

    List<Avance> findByProyectoId(UUID proyectoId);
}