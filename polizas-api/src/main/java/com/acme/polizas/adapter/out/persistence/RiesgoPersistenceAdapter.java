package com.acme.polizas.adapter.out.persistence;

import com.acme.polizas.adapter.out.persistence.entity.RiesgoEntity;
import com.acme.polizas.application.port.out.RiesgoRepositoryPort;
import com.acme.polizas.domain.model.Riesgo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class RiesgoPersistenceAdapter implements RiesgoRepositoryPort {

    private final SpringDataRiesgoRepository repository;

    public RiesgoPersistenceAdapter(SpringDataRiesgoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Riesgo> findByPolizaId(Long polizaId) {
        return repository.findByPolizaId(polizaId).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Riesgo> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Riesgo save(Riesgo riesgo) {
        RiesgoEntity saved = repository.save(toEntity(riesgo));
        return toDomain(saved);
    }

    @Override
    public List<Riesgo> saveAll(List<Riesgo> riesgos) {
        List<RiesgoEntity> entities = riesgos.stream().map(this::toEntity).toList();
        return repository.saveAll(entities).stream().map(this::toDomain).toList();
    }

    private Riesgo toDomain(RiesgoEntity e) {
        return new Riesgo(e.getId(), e.getDescripcion(), e.getEstado(), e.getPolizaId());
    }

    private RiesgoEntity toEntity(Riesgo d) {
        RiesgoEntity e = new RiesgoEntity();
        e.setId(d.getId());
        e.setDescripcion(d.getDescripcion());
        e.setEstado(d.getEstado());
        e.setPolizaId(d.getPolizaId());
        return e;
    }
}
