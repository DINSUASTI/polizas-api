package com.acme.polizas.adapter.out.core;

import com.acme.polizas.application.port.out.CoreEventPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CoreEventLoggerAdapter implements CoreEventPort {

    private static final Logger log = LoggerFactory.getLogger(CoreEventLoggerAdapter.class);

    @Override
    public void enviarEvento(String evento, Long polizaId) {
        log.info("[CORE] Evento enviado. evento={}, polizaId={}", evento, polizaId);
    }
}
