package co.uniproge.infrastructure.adapter.out.persistence.mapper;

import co.uniproge.domain.model.Investigador;
import co.uniproge.infrastructure.adapter.out.persistence.entity.InvestigadorEntity;

public final class InvestigadorMapper {

    private InvestigadorMapper() {
    }

    public static Investigador toDomain(InvestigadorEntity entity) {
        return new Investigador(entity.getId(), entity.getNombre(), entity.getCedula(), entity.getCorreo(), entity.getRol());
    }

    public static InvestigadorEntity toEntity(Investigador domain) {
        InvestigadorEntity entity = new InvestigadorEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setCedula(domain.getCedula());
        entity.setCorreo(domain.getCorreo());
        entity.setRol(domain.getRol());
        return entity;
    }
}