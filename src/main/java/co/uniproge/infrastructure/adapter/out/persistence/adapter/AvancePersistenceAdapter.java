package co.uniproge.infrastructure.adapter.out.persistence.adapter;

import co.uniproge.application.port.output.AvanceRepositoryPort;
import co.uniproge.domain.model.Avance;
import co.uniproge.infrastructure.adapter.out.persistence.entity.AvanceEntity;
import co.uniproge.infrastructure.adapter.out.persistence.entity.ProyectoEntity;
import co.uniproge.infrastructure.adapter.out.persistence.mapper.AvanceMapper;
import co.uniproge.infrastructure.adapter.out.persistence.repository.AvanceJpaRepository;
import co.uniproge.infrastructure.adapter.out.persistence.repository.ProyectoJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
public class AvancePersistenceAdapter implements AvanceRepositoryPort {

    private final AvanceJpaRepository avanceJpaRepository;
    private final ProyectoJpaRepository proyectoJpaRepository;

    public AvancePersistenceAdapter(AvanceJpaRepository avanceJpaRepository, ProyectoJpaRepository proyectoJpaRepository) {
        this.avanceJpaRepository = avanceJpaRepository;
        this.proyectoJpaRepository = proyectoJpaRepository;
    }

    @Override
    @Transactional
    public Avance save(Avance avance) {
        ProyectoEntity proyecto = proyectoJpaRepository.getReferenceById(avance.getProyectoId());
        AvanceEntity entity = new AvanceEntity();
        entity.setId(avance.getId());
        entity.setProyecto(proyecto);
        entity.setDescripcion(avance.getDescripcion());
        entity.setFechaRegistro(avance.getFechaRegistro());
        entity.setPorcentaje(avance.getPorcentaje());
        return AvanceMapper.toDomain(avanceJpaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Avance> findByProyectoId(UUID proyectoId) {
        return avanceJpaRepository.findByProyecto_IdOrderByFechaRegistroDesc(proyectoId).stream().map(AvanceMapper::toDomain).toList();
    }
}