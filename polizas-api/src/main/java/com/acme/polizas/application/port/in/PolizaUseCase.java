package com.acme.polizas.application.port.in;

import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.Poliza;
import com.acme.polizas.domain.model.Riesgo;
import com.acme.polizas.domain.model.TipoPoliza;

import java.math.BigDecimal;
import java.util.List;

public interface PolizaUseCase {
    List<Poliza> listar(TipoPoliza tipo, EstadoPoliza estado);
    List<Riesgo> obtenerRiesgos(Long polizaId);
    Poliza renovar(Long polizaId, BigDecimal ipc);
    Poliza cancelarPoliza(Long polizaId);
    Riesgo agregarRiesgo(Long polizaId, String descripcion);
    Riesgo cancelarRiesgo(Long riesgoId);
}
