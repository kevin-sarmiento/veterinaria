package com.veterinaria.domain.exceptions;

public class MascotaNoEncontradaException extends RuntimeException {
    public MascotaNoEncontradaException(Long id) {
        super("Mascota con id " + id + " no encontrada");
    }
}