package co.uniproge.infrastructure.adapter.out.persistence.repository;

import co.uniproge.infrastructure.adapter.out.persistence.entity.InvestigadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InvestigadorJpaRepository extends JpaRepository<InvestigadorEntity, UUID> {
}