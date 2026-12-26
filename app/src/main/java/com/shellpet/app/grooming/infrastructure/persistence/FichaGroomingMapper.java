// infrastructure/persistence/FichaGroomingMapper.java
package com.shellpet.app.grooming.infrastructure.persistence;

import com.shellpet.app.grooming.domain.model.ChecklistSalud;
import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;
import com.shellpet.app.grooming.domain.model.FichaGrooming;
import com.shellpet.app.grooming.domain.model.Temperamento;

import java.util.Arrays;
import java.util.List;

public class FichaGroomingMapper {

    public static FichaGroomingJpaEntity toEntity(FichaGrooming domain) {
        FichaGroomingJpaEntity entity = new FichaGroomingJpaEntity();
        entity.setId(domain.getId());
        entity.setMascotaId(domain.getMascotaId());
        entity.setFechaIngreso(domain.getFechaIngreso());
        entity.setServicios(String.join(",", domain.getServicios()));

        if (domain.getChecklist() != null) {
            entity.setEstadoPiel(domain.getChecklist().estadoPiel());
            entity.setEstadoPelo(domain.getChecklist().estadoPelo());
            entity.setTieneParasitos(domain.getChecklist().tieneParasitos());
            entity.setTemperamento(domain.getChecklist().temperamento().valor());
            entity.setObservaciones(domain.getChecklist().observaciones());
        }

        entity.setIndicacionesCliente(domain.getIndicacionesCliente());
        entity.setAccesoriosIngreso(domain.getAccesoriosIngreso());
        entity.setGroomerAsignado(domain.getGroomerAsignado());
        entity.setPrecio(domain.getPrecio());
        entity.setEstadoServicio(domain.getEstado().obtenerNombre());

        return entity;
    }

    public static FichaGrooming toDomain(FichaGroomingJpaEntity entity) {
        List<String> serviciosList = Arrays.asList(entity.getServicios().split(","));
        
        ChecklistSalud checklist = new ChecklistSalud(
            entity.getEstadoPiel(),
            entity.getEstadoPelo(),
            entity.getTieneParasitos() != null && entity.getTieneParasitos(),
            Temperamento.de(entity.getTemperamento()),
            entity.getObservaciones()
        );

        EstadoServicioGrooming estado = EstadoGroomingFactory.crearDesdeTexto(entity.getEstadoServicio());

        return new FichaGrooming(
            entity.getId(),
            entity.getMascotaId(),
            entity.getFechaIngreso(),
            serviciosList,
            checklist,
            entity.getIndicacionesCliente(),
            entity.getAccesoriosIngreso(),
            entity.getGroomerAsignado(),
            entity.getPrecio(),
            estado
        );
    }
}