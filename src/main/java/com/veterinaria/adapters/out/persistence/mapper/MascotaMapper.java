package com.veterinaria.adapters.out.persistence.mapper;

import com.veterinaria.adapters.out.persistence.entity.MascotaEntity;
import com.veterinaria.domain.model.Mascota;
import org.springframework.stereotype.Component;

@Component
public class MascotaMapper {

    public Mascota toDomain(MascotaEntity entity){
        return new Mascota(
                entity.getId(),
                entity.getNombre(),
                entity.getEspecie(),
                entity.getClienteId()
        );
    }

    public MascotaEntity toEntity(Mascota domain){
        return new MascotaEntity(
                domain.getId(),
                domain.getNombre(),
                domain.getEspecie(),
                domain.getClienteId(),
                domain.getFechaRegistro()
        );
    }
}