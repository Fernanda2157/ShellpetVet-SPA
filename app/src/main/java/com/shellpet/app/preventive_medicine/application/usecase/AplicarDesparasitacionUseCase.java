package com.shellpet.app.preventive_medicine.application.usecase;

import com.shellpet.app.preventive_medicine.application.dto.AplicarDesparasitacionDTO;
import com.shellpet.app.preventive_medicine.application.dto.DesparasitacionRespuestaDTO;
import com.shellpet.app.preventive_medicine.domain.model.Desparasitacion;
import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;
import com.shellpet.app.preventive_medicine.domain.repository.DesparasitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AplicarDesparasitacionUseCase {

    private final DesparasitacionRepository repository;

    public AplicarDesparasitacionUseCase(DesparasitacionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public DesparasitacionRespuestaDTO ejecutar(AplicarDesparasitacionDTO dto) {
        DosisAplicada dosis = new DosisAplicada(dto.numeroLote(), dto.productoId(), dto.loteId());
        
        Desparasitacion desparasitacion = new Desparasitacion(
            dto.mascotaId(),
            dto.tipo(),
            dto.producto(),
            dto.pesoAnimal(),
            dosis,
            dto.fechaProximaDosis(),
            dto.veterinarioFirmante(),
            dto.observaciones()
        );

        Desparasitacion guardada = repository.guardar(desparasitacion);

        return new DesparasitacionRespuestaDTO(
            guardada.getId(),
            guardada.getMascotaId(),
            guardada.getTipo(),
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