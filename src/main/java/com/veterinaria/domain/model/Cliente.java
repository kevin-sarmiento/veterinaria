package com.veterinaria.domain.model;

import java.util.Objects;

public class Cliente {

    private final Long id;
    private String nombre;
    private String telefono;
    private String correo;

    public Cliente(Long id, String nombre, String telefono, String correo) {
        validarNombre(nombre);
        validarTelefono(telefono);
        validarCorreo(correo);

        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // REGLAS DE NEGOCIO
    public void actualizarContacto(String telefono, String correo) {
        validarTelefono(telefono);
        validarCorreo(correo);

        this.telefono = telefono;
        this.correo = correo;
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre obligatorio");
    }

    private void validarTelefono(String telefono) {
        if (telefono == null || telefono.length() < 7)
            throw new IllegalArgumentException("Teléfono inválido");
    }

    private void validarCorreo(String correo) {
        if (correo == null || !correo.contains("@"))
            throw new IllegalArgumentException("Correo inválido");
    }

    // getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}