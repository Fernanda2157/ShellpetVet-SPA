package com.shellpet.app.preventive_medicine.application.usecase;

import com.shellpet.app.preventive_medicine.application.dto.VacunaRespuestaDTO;
import com.shellpet.app.preventive_medicine.domain.repository.RegistroVacunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultarCarnetVacunasUseCase {

    private final RegistroVacunaRepository repository;

    public ConsultarCarnetVacunasUseCase(RegistroVacunaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<VacunaRespuestaDTO> ejecutar(Long mascotaId) {
        return repository.obtenerCarnetPorMascota(mascotaId)
                .stream()
                .map(v -> new VacunaRespuestaDTO(
                    v.getId(),
                    v.getMascotaId(),
                    v.getVacuna().nombre(),
                    v.getDosis().lote(),
                    v.getDosis().productoId(),
                    v.getDosis().loteId(),
                    v.getFechaAplicacion(),
                    v.getFechaProximoRefuerzo(),
                    v.getVeterinarioFirmante(),
                    v.getObservaciones()
                ))
                .collect(Collectors.toList());
    }
}
