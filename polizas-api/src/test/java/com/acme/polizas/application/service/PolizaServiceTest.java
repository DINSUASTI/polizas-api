package com.acme.polizas.application.service;

import com.acme.polizas.application.port.out.CoreEventPort;
import com.acme.polizas.application.port.out.PolizaRepositoryPort;
import com.acme.polizas.application.port.out.RiesgoRepositoryPort;
import com.acme.polizas.domain.exception.BusinessException;
import com.acme.polizas.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PolizaServiceTest {

    @Mock private PolizaRepositoryPort polizaRepository;
    @Mock private RiesgoRepositoryPort riesgoRepository;
    @Mock private CoreEventPort coreEventPort;

    private PolizaService service;

    @BeforeEach
    void setUp() {
        service = new PolizaService(polizaRepository, riesgoRepository, coreEventPort);
    }

    @Test
    void renovar_ok() {
        Poliza poliza = new Poliza(1L, TipoPoliza.COLECTIVA, EstadoPoliza.ACTIVA, 12,
                new BigDecimal("1000000.00"), new BigDecimal("12000000.00"), List.of());
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));
        when(polizaRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Poliza result = service.renovar(1L, new BigDecimal("0.09"));

        assertEquals(EstadoPoliza.RENOVADA, result.getEstado());
        assertEquals(new BigDecimal("1090000.00"), result.getCanonMensual());
        assertEquals(new BigDecimal("13080000.00"), result.getPrima());
        verify(coreEventPort).enviarEvento("ACTUALIZACION", 1L);
    }

    @Test
    void renovar_cancelada_error() {
        Poliza poliza = new Poliza(3L, TipoPoliza.COLECTIVA, EstadoPoliza.CANCELADA, 6,
                new BigDecimal("1000.00"), new BigDecimal("6000.00"), List.of());
        when(polizaRepository.findById(3L)).thenReturn(Optional.of(poliza));

        assertThrows(BusinessException.class, () -> service.renovar(3L, new BigDecimal("0.09")));
    }

    @Test
    void agregarRiesgo_aIndividual_error() {
        Poliza poliza = new Poliza(2L, TipoPoliza.INDIVIDUAL, EstadoPoliza.ACTIVA, 12,
                new BigDecimal("800000.00"), new BigDecimal("9600000.00"), List.of());
        when(polizaRepository.findById(2L)).thenReturn(Optional.of(poliza));

        assertThrows(BusinessException.class, () -> service.agregarRiesgo(2L, "riesgo extra"));
    }

    @Test
    void cancelarPoliza_cancelaRiesgos() {
        Poliza poliza = new Poliza(1L, TipoPoliza.COLECTIVA, EstadoPoliza.ACTIVA, 12,
                new BigDecimal("1000000.00"), new BigDecimal("12000000.00"), List.of());
        List<Riesgo> riesgos = List.of(
                new Riesgo(101L, "uno", EstadoRiesgo.ACTIVO, 1L),
                new Riesgo(102L, "dos", EstadoRiesgo.ACTIVO, 1L)
        );
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));
        when(polizaRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(riesgoRepository.findByPolizaId(1L)).thenReturn(riesgos);
        when(riesgoRepository.saveAll(any())).thenAnswer(i -> i.getArgument(0));

        Poliza result = service.cancelarPoliza(1L);

        assertEquals(EstadoPoliza.CANCELADA, result.getEstado());
        assertTrue(riesgos.stream().allMatch(r -> r.getEstado() == EstadoRiesgo.CANCELADO));
        verify(coreEventPort).enviarEvento("ACTUALIZACION", 1L);
    }
}
