package co.uniproge.infrastructure.adapter.out.persistence.mapper;

import co.uniproge.domain.model.Proyecto;
import co.uniproge.infrastructure.adapter.out.persistence.entity.InvestigadorEntity;
import co.uniproge.infrastructure.adapter.out.persistence.entity.ProyectoEntity;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public final class ProyectoMapper {

    private ProyectoMapper() {
    }

    public static Proyecto toDomain(ProyectoEntity entity) {
        Set<UUID> investigadorIds = entity.getInvestigadores() == null
                ? Set.of()
                : entity.getInvestigadores().stream().map(InvestigadorEntity::getId).collect(Collectors.toCollection(LinkedHashSet::new));

        return new Proyecto(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getFechaInicio(),
                entity.getFechaFinEstimada(),
                entity.getEstado(),
                entity.isActivo(),
                investigadorIds
        );
    }

    public static ProyectoEntity toEntity(Proyecto domain) {
        ProyectoEntity entity = new ProyectoEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setDescripcion(domain.getDescripcion());
        entity.setFechaInicio(domain.getFechaInicio());
        entity.setFechaFinEstimada(domain.getFechaFinEstimada());
        entity.setEstado(domain.getEstado());
        entity.setActivo(domain.isActivo());
        return entity;
    }
}