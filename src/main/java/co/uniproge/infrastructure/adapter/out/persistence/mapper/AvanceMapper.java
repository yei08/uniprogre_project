package co.uniproge.infrastructure.adapter.out.persistence.mapper;

import co.uniproge.domain.model.Avance;
import co.uniproge.infrastructure.adapter.out.persistence.entity.AvanceEntity;

public final class AvanceMapper {

    private AvanceMapper() {
    }

    public static Avance toDomain(AvanceEntity entity) {
        return new Avance(
                entity.getId(),
                entity.getProyecto().getId(),
                entity.getDescripcion(),
                entity.getFechaRegistro(),
                entity.getPorcentaje()
        );
    }
}