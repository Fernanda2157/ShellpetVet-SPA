// application/usecase/CambiarEstadoGroomingUseCase.java
package com.shellpet.app.grooming.application.usecase;

import com.shellpet.app.grooming.application.dto.FichaGroomingRespuestaDTO;
import com.shellpet.app.grooming.domain.model.FichaGrooming;
import com.shellpet.app.grooming.domain.repository.FichaGroomingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CambiarEstadoGroomingUseCase {

    private final FichaGroomingRepository repository;

    public CambiarEstadoGroomingUseCase(FichaGroomingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public FichaGroomingRespuestaDTO avanzarEstado(Long fichaId, String accion) {
        FichaGrooming ficha = repository.buscarPorId(fichaId)
                .orElseThrow(() -> new IllegalArgumentException("Ficha de grooming no encontrada con ID: " + fichaId));

        switch (accion.toUpperCase()) {
            case "INICIAR" -> ficha.iniciarAtencion();
            case "FINALIZAR" -> ficha.finalizarAtencion();
            case "ENTREGAR" -> ficha.entregarAMascota();
            default -> throw new IllegalArgumentException("Acción no reconocida: " + accion);
        }

        FichaGrooming actualizada = repository.guardar(ficha);

        return new FichaGroomingRespuestaDTO(
            actualizada.getId(),
            actualizada.getMascotaId(),
            actualizada.getFechaIngreso(),
            actualizada.getServicios(),
            actualizada.getChecklist().estadoPiel(),
            actualizada.getChecklist().estadoPelo(),
            actualizada.getChecklist().tieneParasitos(),
            actualizada.getChecklist().temperamento().valor(),
            actualizada.getChecklist().observaciones(),
            actualizada.getIndicacionesCliente(),
            actualizada.getAccesoriosIngreso(),
            actualizada.getGroomerAsignado(),
            actualizada.getPrecio(),
            actualizada.getEstado().obtenerNombre()
        );
    }
}