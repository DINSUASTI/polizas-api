package com.acme.polizas.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Poliza {
    private Long id;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private Integer vigenciaMeses;
    private BigDecimal canonMensual;
    private BigDecimal prima;
    private List<Riesgo> riesgos = new ArrayList<>();

    public Poliza() {}

    public Poliza(Long id, TipoPoliza tipo, EstadoPoliza estado, Integer vigenciaMeses, BigDecimal canonMensual, BigDecimal prima, List<Riesgo> riesgos) {
        this.id = id;
        this.tipo = tipo;
        this.estado = estado;
        this.vigenciaMeses = vigenciaMeses;
        this.canonMensual = canonMensual;
        this.prima = prima;
        this.riesgos = riesgos == null ? new ArrayList<>() : riesgos;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TipoPoliza getTipo() { return tipo; }
    public void setTipo(TipoPoliza tipo) { this.tipo = tipo; }
    public EstadoPoliza getEstado() { return estado; }
    public void setEstado(EstadoPoliza estado) { this.estado = estado; }
    public Integer getVigenciaMeses() { return vigenciaMeses; }
    public void setVigenciaMeses(Integer vigenciaMeses) { this.vigenciaMeses = vigenciaMeses; }
    public BigDecimal getCanonMensual() { return canonMensual; }
    public void setCanonMensual(BigDecimal canonMensual) { this.canonMensual = canonMensual; }
    public BigDecimal getPrima() { return prima; }
    public void setPrima(BigDecimal prima) { this.prima = prima; }
    public List<Riesgo> getRiesgos() { return riesgos; }
    public void setRiesgos(List<Riesgo> riesgos) { this.riesgos = riesgos; }
}
