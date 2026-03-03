package com.veterinaria.domain.ports.out;

import com.veterinaria.domain.model.Mascota;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface MascotaRepositoryPort {

    Mono<Mascota> guardar(Mascota mascota);

    Mono<Mascota> buscarPorId(Long id);

    Flux<Mascota> listarTodas();

    Mono<Void> eliminar(Long id);
}