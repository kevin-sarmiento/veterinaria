package com.veterinaria.application.service;

import com.veterinaria.domain.exceptions.MascotaNoEncontradaException;
import com.veterinaria.domain.model.Mascota;
import com.veterinaria.domain.ports.in.BuscarMascotaUseCase;
import com.veterinaria.domain.ports.in.CrearMascotaUseCase;
import com.veterinaria.domain.ports.out.MascotaRepositoryPort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MascotaService implements CrearMascotaUseCase, BuscarMascotaUseCase {

    private final MascotaRepositoryPort mascotaRepository;

    public MascotaService(MascotaRepositoryPort mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    // ===============================
    // CREAR MASCOTA
    // ===============================
    @Override
    public Mono<Mascota> crear(String nombre, String especie, Long clienteId) {

        // El dominio valida reglas dentro del constructor
        Mascota nuevaMascota = new Mascota(null, nombre, especie, clienteId);

        return mascotaRepository.guardar(nuevaMascota);
    }

    // ===============================
    // BUSCAR POR ID
    // ===============================
    @Override
    public Mono<Mascota> porId(Long id) {
        return mascotaRepository.buscarPorId(id)
                .switchIfEmpty(Mono.error(new MascotaNoEncontradaException(id)));
    }

    // ===============================
    // LISTAR TODAS
    // ===============================
    @Override
    public Flux<Mascota> listar() {
        return mascotaRepository.listarTodas();
    }

    // ===============================
    // CAMBIAR NOMBRE (REGLA DE NEGOCIO)
    // ===============================
    public Mono<Mascota> cambiarNombre(Long id, String nuevoNombre) {

        return mascotaRepository.buscarPorId(id)
                .switchIfEmpty(Mono.error(new MascotaNoEncontradaException(id)))
                .flatMap(mascota -> {
                    mascota.cambiarNombre(nuevoNombre);
                    return mascotaRepository.guardar(mascota);
                });
    }

    // ===============================
    // ELIMINAR
    // ===============================
    public Mono<Void> eliminar(Long id) {

        return mascotaRepository.buscarPorId(id)
                .switchIfEmpty(Mono.error(new MascotaNoEncontradaException(id)))
                .flatMap(m -> mascotaRepository.eliminar(id));
    }
}