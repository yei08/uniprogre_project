package co.uniproge.infrastructure.adapter.out.persistence.adapter;

import co.uniproge.application.port.output.InvestigadorRepositoryPort;
import co.uniproge.domain.model.Investigador;
import co.uniproge.infrastructure.adapter.out.persistence.mapper.InvestigadorMapper;
import co.uniproge.infrastructure.adapter.out.persistence.repository.InvestigadorJpaRepository;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class InvestigadorPersistenceAdapter implements InvestigadorRepositoryPort {

    private final InvestigadorJpaRepository investigadorJpaRepository;

    public InvestigadorPersistenceAdapter(InvestigadorJpaRepository investigadorJpaRepository) {
        this.investigadorJpaRepository = investigadorJpaRepository;
    }

    @SuppressWarnings("null")
    @Override
    @Transactional
    public Investigador save(Investigador investigador) {
        return InvestigadorMapper.toDomain(investigadorJpaRepository.save(InvestigadorMapper.toEntity(investigador)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Investigador> findById(@NonNull UUID id) {
        return investigadorJpaRepository.findById(id).map(InvestigadorMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Investigador> findAll() {
        return investigadorJpaRepository.findAll().stream().map(InvestigadorMapper::toDomain).toList();
    }
}