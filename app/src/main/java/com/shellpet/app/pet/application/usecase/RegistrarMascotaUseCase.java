package com.shellpet.app.pet.application.usecase;

import com.shellpet.app.pet.application.dto.MascotaRespuestaDTO;
import com.shellpet.app.pet.application.dto.RegistrarMascotaDTO;
import com.shellpet.app.pet.domain.model.*;
import com.shellpet.app.pet.domain.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrarMascotaUseCase {

    private final MascotaRepository repository;

    public RegistrarMascotaUseCase(MascotaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MascotaRespuestaDTO ejecutar(RegistrarMascotaDTO dto) {
        Mascota nuevaMascota = new Mascota(
            dto.clienteId(),
            dto.nombre(),
            Especie.de(dto.especie()),
            Raza.de(dto.raza()),
            dto.fechaNacimiento(),
            SexoMascota.de(dto.sexo()),
            dto.esterilizado(),
            TipoManto.de(dto.tipoManto()),
            dto.observacionesMedicas()
        );

        Mascota guardada = repository.guardar(nuevaMascota);

        return mapToRespuestaDTO(guardada);
    }

    private MascotaRespuestaDTO mapToRespuestaDTO(Mascota m) {
        return new MascotaRespuestaDTO(
            m.getId(),
            m.getClienteId(),
            m.getNombre(),
            m.getEspecie().valor(),
            m.getRaza().nombre(),
            m.getFechaNacimiento(),
            m.getSexo().valor(),
            m.isEsterilizado(),
            m.getTipoManto().tipo(),
            m.getObservacionesMedicas(),
            m.getCreadoEn()
        );
    }
}