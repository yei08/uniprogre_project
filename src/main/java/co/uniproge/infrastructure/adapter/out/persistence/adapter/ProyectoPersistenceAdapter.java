package co.uniproge.infrastructure.adapter.out.persistence.adapter;

import co.uniproge.application.port.output.ProyectoRepositoryPort;
import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.domain.model.Proyecto;
import co.uniproge.infrastructure.adapter.out.persistence.entity.InvestigadorEntity;
import co.uniproge.infrastructure.adapter.out.persistence.entity.ProyectoEntity;
import co.uniproge.infrastructure.adapter.out.persistence.mapper.ProyectoMapper;
import co.uniproge.infrastructure.adapter.out.persistence.repository.InvestigadorJpaRepository;
import co.uniproge.infrastructure.adapter.out.persistence.repository.ProyectoJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Component
public class ProyectoPersistenceAdapter implements ProyectoRepositoryPort {

    private final ProyectoJpaRepository proyectoJpaRepository;
    private final InvestigadorJpaRepository investigadorJpaRepository;

    public ProyectoPersistenceAdapter(ProyectoJpaRepository proyectoJpaRepository,
                                      InvestigadorJpaRepository investigadorJpaRepository) {
        this.proyectoJpaRepository = proyectoJpaRepository;
        this.investigadorJpaRepository = investigadorJpaRepository;
    }

    @Override
    @Transactional
    public Proyecto save(Proyecto proyecto) {
        ProyectoEntity entity = ProyectoMapper.toEntity(proyecto);
        Set<InvestigadorEntity> investigadores = new LinkedHashSet<>();
        for (UUID investigadorId : proyecto.getInvestigadorIds()) {
            investigadores.add(investigadorJpaRepository.getReferenceById(investigadorId));
        }
        entity.setInvestigadores(investigadores);
        return ProyectoMapper.toDomain(proyectoJpaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Proyecto> findById(UUID id) {
        return proyectoJpaRepository.findById(id).map(ProyectoMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> findAll() {
        return proyectoJpaRepository.findAll().stream().map(ProyectoMapper::toDomain).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> findByEstado(EstadoProyecto estado) {
        return proyectoJpaRepository.findByEstado(estado).stream().map(ProyectoMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        proyectoJpaRepository.deleteById(id);
    }
}