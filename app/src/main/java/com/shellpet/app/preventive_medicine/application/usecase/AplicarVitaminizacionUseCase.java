package com.shellpet.app.preventive_medicine.application.usecase;

import com.shellpet.app.preventive_medicine.application.dto.AplicarVitaminizacionDTO;
import com.shellpet.app.preventive_medicine.application.dto.VitaminizacionRespuestaDTO;
import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;
import com.shellpet.app.preventive_medicine.domain.model.Vitaminizacion;
import com.shellpet.app.preventive_medicine.domain.repository.VitaminizacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AplicarVitaminizacionUseCase {

    private final VitaminizacionRepository repository;

    public AplicarVitaminizacionUseCase(VitaminizacionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public VitaminizacionRespuestaDTO ejecutar(AplicarVitaminizacionDTO dto) {
        DosisAplicada dosis = new DosisAplicada(dto.numeroLote(), dto.productoId(), dto.loteId());
        
        Vitaminizacion vitaminizacion = new Vitaminizacion(
            dto.mascotaId(),
            dto.producto(),
            dto.pesoAnimal(),
            dosis,
            dto.fechaProximaDosis(),
            dto.veterinarioFirmante(),
            dto.observaciones()
        );

        Vitaminizacion guardada = repository.guardar(vitaminizacion);

        return new VitaminizacionRespuestaDTO(
            guardada.getId(),
            guardada.getMascotaId(),
            guardada.getProducto(),
            guardada.getPesoAnimal(),
            guardada.getDosis().lote(),
            guardada.getFechaAplicacion(),
            guardada.getFechaProximaDosis(),
            guardada.getVeterinarioFirmante(),
            guardada.getObservaciones()
        );
    }
}