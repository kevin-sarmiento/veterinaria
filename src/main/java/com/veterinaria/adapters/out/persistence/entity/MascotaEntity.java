package com.veterinaria.adapters.out.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("mascotas")
public class MascotaEntity {

    @Id
    private Long id;
    private String nombre;
    private String especie;
    private Long clienteId;
    private LocalDateTime fechaRegistro;

    public MascotaEntity() {}

    public MascotaEntity(Long id, String nombre, String especie, Long clienteId, LocalDateTime fechaRegistro) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.clienteId = clienteId;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public Long getClienteId() { return clienteId; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}