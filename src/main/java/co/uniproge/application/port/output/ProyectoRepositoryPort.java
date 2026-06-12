package co.uniproge.application.port.output;

import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.domain.model.Proyecto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProyectoRepositoryPort {

    Proyecto save(Proyecto proyecto);

    Optional<Proyecto> findById(UUID id);

    List<Proyecto> findAll();

    List<Proyecto> findByEstado(EstadoProyecto estado);

    void deleteById(UUID id);
}