package com.veterinaria.adapters.out.persistence.repository;

import com.veterinaria.adapters.out.persistence.entity.MascotaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringMascotaRepository extends ReactiveCrudRepository<MascotaEntity, Long> {
}