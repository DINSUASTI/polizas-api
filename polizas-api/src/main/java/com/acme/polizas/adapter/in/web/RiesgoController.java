package com.acme.polizas.adapter.in.web;

import com.acme.polizas.adapter.in.web.dto.RiesgoResponse;
import com.acme.polizas.application.port.in.PolizaUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/riesgos")
@Tag(name = "Riesgos")
public class RiesgoController {

    private final PolizaUseCase polizaUseCase;
    private final PolizaMapper mapper;

    public RiesgoController(PolizaUseCase polizaUseCase, PolizaMapper mapper) {
        this.polizaUseCase = polizaUseCase;
        this.mapper = mapper;
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar riesgo")
    public RiesgoResponse cancelar(@PathVariable Long id) {
        return mapper.toResponse(polizaUseCase.cancelarRiesgo(id));
    }
}
