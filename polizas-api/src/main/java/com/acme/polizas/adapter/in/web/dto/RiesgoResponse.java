package com.acme.polizas.adapter.in.web.dto;

import com.acme.polizas.domain.model.EstadoRiesgo;

public record RiesgoResponse(Long id, String descripcion, EstadoRiesgo estado, Long polizaId) {}
