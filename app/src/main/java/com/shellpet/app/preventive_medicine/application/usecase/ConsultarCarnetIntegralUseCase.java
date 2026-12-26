package com.shellpet.app.preventive_medicine.application.usecase;

import com.shellpet.app.preventive_medicine.application.dto.CarnetItemRespuestaDTO;
import com.shellpet.app.preventive_medicine.domain.repository.DesparasitacionRepository;
import com.shellpet.app.preventive_medicine.domain.repository.RegistroVacunaRepository;
import com.shellpet.app.preventive_medicine.domain.repository.VitaminizacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ConsultarCarnetIntegralUseCase {

    private final RegistroVacunaRepository vacunaRepository;
    private final DesparasitacionRepository desparasitacionRepository;
    private final VitaminizacionRepository vitaminizacionRepository;

    public ConsultarCarnetIntegralUseCase(RegistroVacunaRepository vacunaRepository,
                                        DesparasitacionRepository desparasitacionRepository,
                                        VitaminizacionRepository vitaminizacionRepository) {
        this.vacunaRepository = vacunaRepository;
        this.desparasitacionRepository = desparasitacionRepository;
        this.vitaminizacionRepository = vitaminizacionRepository;
    }

    @Transactional(readOnly = true)
    public List<CarnetItemRespuestaDTO> ejecutar(Long mascotaId) {
        List<CarnetItemRespuestaDTO> carnet = new ArrayList<>();

        vacunaRepository.obtenerCarnetPorMascota(mascotaId).forEach(v -> 
            carnet.add(new CarnetItemRespuestaDTO(
                v.getId(), v.getMascotaId(), "VACUNA",
                v.getVacuna().nombre(), null, v.getDosis().lote(),
                v.getFechaAplicacion(), v.getFechaProximoRefuerzo(),
                v.getVeterinarioFirmante(), v.getObservaciones()
            ))
        );

        desparasitacionRepository.obtenerPorMascota(mascotaId).forEach(d -> 
            carnet.add(new CarnetItemRespuestaDTO(
                d.getId(), d.getMascotaId(), "DESPARASITACION_" + d.getTipo(),
                d.getProducto(), d.getPesoAnimal(), d.getDosis().lote(),
                d.getFechaAplicacion(), d.getFechaProximaDosis(),
                d.getVeterinarioFirmante(), d.getObservaciones()
            ))
        );

        vitaminizacionRepository.obtenerPorMascota(mascotaId).forEach(vt -> 
            carnet.add(new CarnetItemRespuestaDTO(
                vt.getId(), vt.getMascotaId(), "VITAMINIZACION",
                vt.getProducto(), vt.getPesoAnimal(), vt.getDosis().lote(),
                vt.getFechaAplicacion(), vt.getFechaProximaDosis(),
                vt.getVeterinarioFirmante(), vt.getObservaciones()
            ))
        );

        carnet.sort(Comparator.comparing(CarnetItemRespuestaDTO::fechaAplicacion).reversed());
        return carnet;
    }
}