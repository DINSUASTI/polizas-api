package com.acme.polizas.domain.model;

public class Riesgo {
    private Long id;
    private String descripcion;
    private EstadoRiesgo estado;
    private Long polizaId;

    public Riesgo() {}

    public Riesgo(Long id, String descripcion, EstadoRiesgo estado, Long polizaId) {
        this.id = id;
        this.descripcion = descripcion;
        this.estado = estado;
        this.polizaId = polizaId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public EstadoRiesgo getEstado() { return estado; }
    public void setEstado(EstadoRiesgo estado) { this.estado = estado; }
    public Long getPolizaId() { return polizaId; }
    public void setPolizaId(Long polizaId) { this.polizaId = polizaId; }
}
