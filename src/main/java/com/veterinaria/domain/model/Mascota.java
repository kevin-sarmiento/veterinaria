package com.veterinaria.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Mascota {

    private final Long id;
    private String nombre;
    private String especie;
    private final LocalDateTime fechaRegistro;
    private Long clienteId;

    public Mascota(Long id, String nombre, String especie, Long clienteId) {
        validarNombre(nombre);
        validarEspecie(especie);

        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.clienteId = clienteId;
        this.fechaRegistro = LocalDateTime.now();
    }

    // REGLAS DE NEGOCIO
    public void cambiarNombre(String nuevoNombre) {
        validarNombre(nuevoNombre);
        this.nombre = nuevoNombre;
    }

    public void cambiarEspecie(String nuevaEspecie) {
        validarEspecie(nuevaEspecie);
        this.especie = nuevaEspecie;
    }

    public void asignarCliente(Long clienteId) {
        if (clienteId == null || clienteId <= 0)
            throw new IllegalArgumentException("Cliente inválido");
        this.clienteId = clienteId;
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre de la mascota es obligatorio");
    }

    private void validarEspecie(String especie) {
        if (especie == null || especie.isBlank())
            throw new IllegalArgumentException("La especie es obligatoria");
    }

    // getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public Long getClienteId() { return clienteId; }

    // igualdad de negocio
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mascota mascota)) return false;
        return Objects.equals(id, mascota.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}