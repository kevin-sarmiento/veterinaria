package com.veterinaria.config;

import com.veterinaria.adapters.out.persistence.MascotaRepositoryAdapter;
import com.veterinaria.adapters.out.persistence.mapper.MascotaMapper;
import com.veterinaria.adapters.out.persistence.repository.SpringMascotaRepository;
import com.veterinaria.application.service.MascotaService;
import com.veterinaria.domain.ports.in.BuscarMascotaUseCase;
import com.veterinaria.domain.ports.in.CrearMascotaUseCase;
import com.veterinaria.domain.ports.out.MascotaRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    // =========================
    // OUTBOUND PORT (Repository)
    // =========================
    @Bean
    MascotaRepositoryPort mascotaRepositoryPort(SpringMascotaRepository repository,
                                                MascotaMapper mapper) {
        return new MascotaRepositoryAdapter(repository, mapper);
    }

    // =========================
    // APPLICATION SERVICE
    // =========================
    @Bean
    MascotaService mascotaService(MascotaRepositoryPort repositoryPort) {
        return new MascotaService(repositoryPort);
    }

    // =========================
    // INBOUND PORTS (UseCases)
    // =========================
    @Bean
    CrearMascotaUseCase crearMascotaUseCase(MascotaService service) {
        return service;
    }

    @Bean
    BuscarMascotaUseCase buscarMascotaUseCase(MascotaService service) {
        return service;
    }
}