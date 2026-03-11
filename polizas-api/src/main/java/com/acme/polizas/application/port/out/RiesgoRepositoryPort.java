package com.acme.polizas.application.port.out;

import com.acme.polizas.domain.model.Riesgo;

import java.util.List;
import java.util.Optional;

public interface RiesgoRepositoryPort {
    List<Riesgo> findByPolizaId(Long polizaId);
    Optional<Riesgo> findById(Long id);
    Riesgo save(Riesgo riesgo);
    List<Riesgo> saveAll(List<Riesgo> riesgos);
}
