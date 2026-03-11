package com.acme.polizas.adapter.in.web;

import com.acme.polizas.adapter.in.web.dto.CrearRiesgoRequest;
import com.acme.polizas.adapter.in.web.dto.PolizaResponse;
import com.acme.polizas.adapter.in.web.dto.RiesgoResponse;
import com.acme.polizas.application.port.in.PolizaUseCase;
import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.TipoPoliza;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/polizas")
@Tag(name = "Pólizas")
public class PolizaController {

    private final PolizaUseCase polizaUseCase;
    private final PolizaMapper mapper;

    public PolizaController(PolizaUseCase polizaUseCase, PolizaMapper mapper) {
        this.polizaUseCase = polizaUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    @Operation(summary = "Listar pólizas por tipo y estado")
    public List<PolizaResponse> listar(@RequestParam(required = false) TipoPoliza tipo,
                                       @RequestParam(required = false) EstadoPoliza estado) {
        return polizaUseCase.listar(tipo, estado).stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}/riesgos")
    @Operation(summary = "Consultar riesgos de una póliza")
    public List<RiesgoResponse> obtenerRiesgos(@PathVariable Long id) {
        return polizaUseCase.obtenerRiesgos(id).stream().map(mapper::toResponse).toList();
    }

    @PostMapping("/{id}/renovar")
    @Operation(summary = "Renovar póliza aumentando canon y prima por IPC")
    public PolizaResponse renovar(@PathVariable Long id,
                                  @RequestParam(defaultValue = "0.09")
                                  @Parameter(description = "IPC en decimal. Ejemplo 0.09 = 9%") BigDecimal ipc) {
        return mapper.toResponse(polizaUseCase.renovar(id, ipc));
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar póliza y todos sus riesgos")
    public PolizaResponse cancelar(@PathVariable Long id) {
        return mapper.toResponse(polizaUseCase.cancelarPoliza(id));
    }

    @PostMapping("/{id}/riesgos")
    @Operation(summary = "Agregar riesgo a una póliza colectiva")
    public RiesgoResponse agregarRiesgo(@PathVariable Long id, @RequestBody @Valid CrearRiesgoRequest request) {
        return mapper.toResponse(polizaUseCase.agregarRiesgo(id, request.descripcion()));
    }
}
