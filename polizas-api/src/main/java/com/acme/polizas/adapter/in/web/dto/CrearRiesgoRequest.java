package com.acme.polizas.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CrearRiesgoRequest(@NotBlank String descripcion) {}
