package com.acme.polizas.adapter.out.persistence;

import com.acme.polizas.adapter.out.persistence.entity.PolizaEntity;
import com.acme.polizas.application.port.out.PolizaRepositoryPort;
import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.Poliza;
import com.acme.polizas.domain.model.TipoPoliza;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PolizaPersistenceAdapter implements PolizaRepositoryPort {

    private final SpringDataPolizaRepository repository;

    public PolizaPersistenceAdapter(SpringDataPolizaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Poliza> findByFilters(TipoPoliza tipo, EstadoPoliza estado) {
        return repository.findAll().stream()
                .filter(p -> tipo == null || p.getTipo() == tipo)
                .filter(p -> estado == null || p.getEstado() == estado)
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Poliza> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Poliza save(Poliza poliza) {
        PolizaEntity saved = repository.save(toEntity(poliza));
        return toDomain(saved);
    }

    private Poliza toDomain(PolizaEntity e) {
        return new Poliza(e.getId(), e.getTipo(), e.getEstado(), e.getVigenciaMeses(), e.getCanonMensual(), e.getPrima(), null);
    }

    private PolizaEntity toEntity(Poliza d) {
        PolizaEntity e = new PolizaEntity();
        e.setId(d.getId());
        e.setTipo(d.getTipo());
        e.setEstado(d.getEstado());
        e.setVigenciaMeses(d.getVigenciaMeses());
        e.setCanonMensual(d.getCanonMensual());
        e.setPrima(d.getPrima());
        return e;
    }
}
