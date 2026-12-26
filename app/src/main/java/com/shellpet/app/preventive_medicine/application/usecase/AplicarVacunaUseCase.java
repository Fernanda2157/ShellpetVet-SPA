package com.shellpet.app.preventive_medicine.application.usecase;

import com.shellpet.app.preventive_medicine.application.dto.AplicarVacunaDTO;
import com.shellpet.app.preventive_medicine.application.dto.VacunaRespuestaDTO;
import com.shellpet.app.preventive_medicine.domain.event.VacunaAplicadaEvent;
import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;
import com.shellpet.app.preventive_medicine.domain.model.RegistroVacuna;
import com.shellpet.app.preventive_medicine.domain.model.TipoVacuna;
import com.shellpet.app.preventive_medicine.domain.repository.RegistroVacunaRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AplicarVacunaUseCase {

    private final RegistroVacunaRepository repository;
    private final ApplicationEventPublisher eventPublisher;

    public AplicarVacunaUseCase(RegistroVacunaRepository repository, ApplicationEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public VacunaRespuestaDTO ejecutar(AplicarVacunaDTO dto) {
        DosisAplicada dosis = new DosisAplicada(dto.numeroLote(), dto.productoId(), dto.loteId());
        
        RegistroVacuna nuevaVacuna = new RegistroVacuna(
            dto.mascotaId(),
            TipoVacuna.de(dto.nombreVacuna()),
            dosis,
            dto.fechaProximoRefuerzo(),
            dto.veterinarioFirmante(),
            dto.observaciones()
        );

        RegistroVacuna guardada = repository.guardar(nuevaVacuna);

        // Disparar Evento de Dominio para que el módulo de Inventario descuente el Stock
        if (guardada.getDosis().productoId() != null) {
            eventPublisher.publishEvent(new VacunaAplicadaEvent(
                guardada.getId(),
                guardada.getMascotaId(),
                guardada.getDosis().productoId(),
                guardada.getDosis().loteId(),
                guardada.getDosis().lote(),
                guardada.getFechaAplicacion()
            ));
        }

        return mapToRespuestaDTO(guardada);
    }

    private VacunaRespuestaDTO mapToRespuestaDTO(RegistroVacuna v) {
        return new VacunaRespuestaDTO(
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
        );
    }
}
