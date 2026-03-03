package com.veterinaria.domain.ports.in;

import com.veterinaria.domain.model.Mascota;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BuscarMascotaUseCase {

    Mono<Mascota> porId(Long id);

    Flux<Mascota> listar();
}