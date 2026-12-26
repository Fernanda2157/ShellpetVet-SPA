package com.shellpet.app.pet.infrastructure.persistence;

import com.shellpet.app.pet.application.dto.MascotaRespuestaDTO;
import com.shellpet.app.pet.domain.model.*;

public class MascotaMapper {

    public static MascotaJpaEntity toEntity(Mascota domain) {
        MascotaJpaEntity entity = new MascotaJpaEntity();
        entity.setId(domain.getId());
        entity.setClienteId(domain.getClienteId());
        entity.setNombre(domain.getNombre());
        entity.setEspecie(domain.getEspecie().valor());
        entity.setRaza(domain.getRaza().nombre());
        entity.setFechaNacimiento(domain.getFechaNacimiento());
        entity.setSexo(domain.getSexo().valor());
        entity.setEsterilizado(domain.isEsterilizado());
        entity.setTipoManto(domain.getTipoManto().tipo());
        entity.setObservacionesMedicas(domain.getObservacionesMedicas());
        entity.setCreadoEn(domain.getCreadoEn());
        return entity;
    }

    public static Mascota toDomain(MascotaJpaEntity entity) {
        return new Mascota(
            entity.getId(),
            entity.getClienteId(),
            entity.getNombre(),
            Especie.de(entity.getEspecie()),
            Raza.de(entity.getRaza()),
            entity.getFechaNacimiento(),
            SexoMascota.de(entity.getSexo()),
            entity.getEsterilizado() != null && entity.getEsterilizado(),
            TipoManto.de(entity.getTipoManto()),
            entity.getObservacionesMedicas(),
            entity.getCreadoEn()
        );
    }
    public static MascotaRespuestaDTO toDto(Mascota domain) {
        if (domain == null) return null;
        return new MascotaRespuestaDTO(
            domain.getId(),
            domain.getClienteId(),
            domain.getNombre(),
            domain.getEspecie() != null ? domain.getEspecie().valor() : null,
            domain.getRaza() != null ? domain.getRaza().nombre() : null,
            domain.getFechaNacimiento(),
            domain.getSexo() != null ? domain.getSexo().valor() : null,
            domain.isEsterilizado(),
            domain.getTipoManto() != null ? domain.getTipoManto().tipo() : null,
            domain.getObservacionesMedicas(),
            domain.getCreadoEn()
        );
    }
}