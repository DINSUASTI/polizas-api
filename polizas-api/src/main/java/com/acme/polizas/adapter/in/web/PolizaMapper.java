package com.acme.polizas.adapter.in.web;

import com.acme.polizas.adapter.in.web.dto.PolizaResponse;
import com.acme.polizas.adapter.in.web.dto.RiesgoResponse;
import com.acme.polizas.domain.model.Poliza;
import com.acme.polizas.domain.model.Riesgo;
import org.springframework.stereotype.Component;

@Component
public class PolizaMapper {
    public PolizaResponse toResponse(Poliza poliza) {
        return new PolizaResponse(poliza.getId(), poliza.getTipo(), poliza.getEstado(),
                poliza.getVigenciaMeses(), poliza.getCanonMensual(), poliza.getPrima());
    }

    public RiesgoResponse toResponse(Riesgo riesgo) {
        return new RiesgoResponse(riesgo.getId(), riesgo.getDescripcion(), riesgo.getEstado(), riesgo.getPolizaId());
    }
}
