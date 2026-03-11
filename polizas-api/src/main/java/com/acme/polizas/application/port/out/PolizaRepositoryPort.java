package com.acme.polizas.application.port.out;

import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.Poliza;
import com.acme.polizas.domain.model.TipoPoliza;

import java.util.List;
import java.util.Optional;

public interface PolizaRepositoryPort {
    List<Poliza> findByFilters(TipoPoliza tipo, EstadoPoliza estado);
    Optional<Poliza> findById(Long id);
    Poliza save(Poliza poliza);
}
