package com.acme.polizas.adapter.in.web.dto;

import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.TipoPoliza;

import java.math.BigDecimal;

public record PolizaResponse(Long id, TipoPoliza tipo, EstadoPoliza estado, Integer vigenciaMeses,
                             BigDecimal canonMensual, BigDecimal prima) {}
