package com.acme.polizas.adapter.in.web;

import com.acme.polizas.adapter.in.web.dto.CoreEventoRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    private static final Logger log = LoggerFactory.getLogger(CoreMockController.class);

    @PostMapping("/evento")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, Object> registrar(@RequestBody @Valid CoreEventoRequest request) {
        log.info("[CORE-MOCK] Operación intentó enviarse al CORE. evento={}, polizaId={}", request.evento(), request.polizaId());
        return Map.of("status", "RECIBIDO", "evento", request.evento(), "polizaId", request.polizaId());
    }
}
