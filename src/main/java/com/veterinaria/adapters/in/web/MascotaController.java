package com.veterinaria.adapters.in.web;

import com.veterinaria.adapters.in.web.dto.MascotaRequest;
import com.veterinaria.adapters.in.web.dto.MascotaResponse;
import com.veterinaria.domain.ports.in.BuscarMascotaUseCase;
import com.veterinaria.domain.ports.in.CrearMascotaUseCase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final CrearMascotaUseCase crearMascota;
    private final BuscarMascotaUseCase buscarMascota;

    public MascotaController(@Qualifier("crearMascotaUseCase") CrearMascotaUseCase crearMascota,
                             @Qualifier("buscarMascotaUseCase") BuscarMascotaUseCase buscarMascota) {
        this.crearMascota = crearMascota;
        this.buscarMascota = buscarMascota;
    }

    @PostMapping
    public Mono<MascotaResponse> crear(@RequestBody MascotaRequest request){
        return crearMascota.crear(request.nombre(), request.especie(), request.clienteId())
                .map(MascotaResponse::from);
    }

    @GetMapping("/{id}")
    public Mono<MascotaResponse> obtener(@PathVariable Long id){
        return buscarMascota.porId(id)
                .map(MascotaResponse::from);
    }

    @GetMapping
    public Flux<MascotaResponse> listar(){
        return buscarMascota.listar()
                .map(MascotaResponse::from);
    }
}