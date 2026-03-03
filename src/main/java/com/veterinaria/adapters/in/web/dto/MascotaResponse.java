package com.veterinaria.adapters.in.web.dto;

import com.veterinaria.domain.model.Mascota;

import java.time.LocalDateTime;

public record MascotaResponse(
        Long id,
        String nombre,
        String especie,
        Long clienteId,
        LocalDateTime fechaRegistro
) {
    public static MascotaResponse from(Mascota mascota){
        return new MascotaResponse(
                mascota.getId(),
                mascota.getNombre(),
                mascota.getEspecie(),
                mascota.getClienteId(),
                mascota.getFechaRegistro()
        );
    }
}