package com.acme.polizas.application.port.out;

public interface CoreEventPort {
    void enviarEvento(String evento, Long polizaId);
}
