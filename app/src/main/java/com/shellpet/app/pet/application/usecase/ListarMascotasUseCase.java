package com.shellpet.app.pet.application.usecase;

import com.shellpet.app.pet.application.dto.MascotaRespuestaDTO;
import com.shellpet.app.pet.domain.model.Mascota;
import com.shellpet.app.pet.domain.repository.MascotaRepository;
import com.shellpet.app.pet.infrastructure.persistence.MascotaMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarMascotasUseCase {

    private final MascotaRepository mascotaRepository;

    public ListarMascotasUseCase(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    public List<MascotaRespuestaDTO> ejecutar() {
        List<Mascota> mascotas = mascotaRepository.findAll();
        return mascotas.stream()
            .map(MascotaMapper::toDto)
            .collect(Collectors.toList());
    }
}