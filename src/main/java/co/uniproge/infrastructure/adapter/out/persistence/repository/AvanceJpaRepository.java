package co.uniproge.infrastructure.adapter.out.persistence.repository;

import co.uniproge.infrastructure.adapter.out.persistence.entity.AvanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AvanceJpaRepository extends JpaRepository<AvanceEntity, UUID> {

    List<AvanceEntity> findByProyecto_IdOrderByFechaRegistroDesc(UUID proyectoId);
}