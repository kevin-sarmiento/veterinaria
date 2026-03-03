package com.veterinaria.adapters.out.persistence;

import com.veterinaria.adapters.out.persistence.mapper.MascotaMapper;
import com.veterinaria.adapters.out.persistence.repository.SpringMascotaRepository;
import com.veterinaria.domain.model.Mascota;
import com.veterinaria.domain.ports.out.MascotaRepositoryPort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MascotaRepositoryAdapter implements MascotaRepositoryPort {

    private final SpringMascotaRepository repository;
    private final MascotaMapper mapper;

    public MascotaRepositoryAdapter(SpringMascotaRepository repository, MascotaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Mascota> guardar(Mascota mascota) {
        return repository.save(mapper.toEntity(mascota))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Mascota> buscarPorId(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Mascota> listarTodas() {
        return repository.findAll()
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        return repository.deleteById(id);
    }
}