package co.uniproge.infrastructure.adapter.out.persistence.repository;

import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.infrastructure.adapter.out.persistence.entity.ProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProyectoJpaRepository extends JpaRepository<ProyectoEntity, UUID> {

    List<ProyectoEntity> findByEstado(EstadoProyecto estado);
}