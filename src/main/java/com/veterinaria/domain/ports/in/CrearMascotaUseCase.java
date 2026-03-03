package com.veterinaria.domain.ports.in;

import com.veterinaria.domain.model.Mascota;
import reactor.core.publisher.Mono;

public interface CrearMascotaUseCase {
    Mono<Mascota> crear(String nombre, String especie, Long clienteId);
}