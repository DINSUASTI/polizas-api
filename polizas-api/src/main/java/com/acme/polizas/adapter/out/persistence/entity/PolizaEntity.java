package com.acme.polizas.adapter.out.persistence.entity;

import com.acme.polizas.domain.model.EstadoPoliza;
import com.acme.polizas.domain.model.TipoPoliza;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "polizas")
public class PolizaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;

    private Integer vigenciaMeses;
    private BigDecimal canonMensual;
    private BigDecimal prima;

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
}
