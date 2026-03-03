package com.veterinaria.adapters.in.web.dto;

public record MascotaRequest(
        String nombre,
        String especie,
        Long clienteId
) {}