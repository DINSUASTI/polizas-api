package com.acme.polizas.application.service;

import com.acme.polizas.application.port.in.PolizaUseCase;
import com.acme.polizas.application.port.out.CoreEventPort;
import com.acme.polizas.application.port.out.PolizaRepositoryPort;
import com.acme.polizas.application.port.out.RiesgoRepositoryPort;
import com.acme.polizas.domain.exception.BusinessException;
import com.acme.polizas.domain.exception.NotFoundException;
import com.acme.polizas.domain.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional
public class PolizaService implements PolizaUseCase {

    private final PolizaRepositoryPort polizaRepository;
    private final RiesgoRepositoryPort riesgoRepository;
    private final CoreEventPort coreEventPort;

    public PolizaService(PolizaRepositoryPort polizaRepository,
                         RiesgoRepositoryPort riesgoRepository,
                         CoreEventPort coreEventPort) {
        this.polizaRepository = polizaRepository;
        this.riesgoRepository = riesgoRepository;
        this.coreEventPort = coreEventPort;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Poliza> listar(TipoPoliza tipo, EstadoPoliza estado) {
        return polizaRepository.findByFilters(tipo, estado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Riesgo> obtenerRiesgos(Long polizaId) {
        validarExistenciaPoliza(polizaId);
        return riesgoRepository.findByPolizaId(polizaId);
    }

    @Override
    public Poliza renovar(Long polizaId, BigDecimal ipc) {
        Poliza poliza = validarExistenciaPoliza(polizaId);

        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new BusinessException("No se puede renovar una póliza cancelada");
        }

        BigDecimal factor = BigDecimal.ONE.add(ipc);
        BigDecimal nuevoCanon = poliza.getCanonMensual().multiply(factor).setScale(2, RoundingMode.HALF_UP);
        BigDecimal nuevaPrima = nuevoCanon.multiply(BigDecimal.valueOf(poliza.getVigenciaMeses())).setScale(2, RoundingMode.HALF_UP);

        poliza.setCanonMensual(nuevoCanon);
        poliza.setPrima(nuevaPrima);
        poliza.setEstado(EstadoPoliza.RENOVADA);

        Poliza actualizada = polizaRepository.save(poliza);
        coreEventPort.enviarEvento("ACTUALIZACION", polizaId);
        return actualizada;
    }

    @Override
    public Poliza cancelarPoliza(Long polizaId) {
        Poliza poliza = validarExistenciaPoliza(polizaId);
        poliza.setEstado(EstadoPoliza.CANCELADA);
        Poliza actualizada = polizaRepository.save(poliza);

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(polizaId);
        riesgos.forEach(r -> r.setEstado(EstadoRiesgo.CANCELADO));
        riesgoRepository.saveAll(riesgos);

        coreEventPort.enviarEvento("ACTUALIZACION", polizaId);
        return actualizada;
    }

    @Override
    public Riesgo agregarRiesgo(Long polizaId, String descripcion) {
        Poliza poliza = validarExistenciaPoliza(polizaId);

        if (poliza.getTipo() != TipoPoliza.COLECTIVA) {
            throw new BusinessException("Solo las pólizas colectivas pueden agregar riesgos");
        }

        Riesgo riesgo = new Riesgo(null, descripcion, EstadoRiesgo.ACTIVO, polizaId);
        Riesgo creado = riesgoRepository.save(riesgo);
        coreEventPort.enviarEvento("ACTUALIZACION", polizaId);
        return creado;
    }

    @Override
    public Riesgo cancelarRiesgo(Long riesgoId) {
        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new NotFoundException("Riesgo no encontrado: " + riesgoId));

        riesgo.setEstado(EstadoRiesgo.CANCELADO);
        Riesgo actualizado = riesgoRepository.save(riesgo);
        coreEventPort.enviarEvento("ACTUALIZACION", riesgo.getPolizaId());
        return actualizado;
    }

    private Poliza validarExistenciaPoliza(Long polizaId) {
        return polizaRepository.findById(polizaId)
                .orElseThrow(() -> new NotFoundException("Póliza no encontrada: " + polizaId));
    }
}
