package com.shellpet.app.grooming.application.usecase;

import com.shellpet.app.grooming.application.dto.FichaGroomingRespuestaDTO;
import com.shellpet.app.grooming.application.dto.RegistrarFichaGroomingDTO;
import com.shellpet.app.grooming.domain.model.ChecklistSalud;
import com.shellpet.app.grooming.domain.model.FichaGrooming;
import com.shellpet.app.grooming.domain.model.Temperamento;
import com.shellpet.app.grooming.domain.repository.FichaGroomingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrarIngresoGroomingUseCase {

    private final FichaGroomingRepository repository;

    public RegistrarIngresoGroomingUseCase(FichaGroomingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public FichaGroomingRespuestaDTO ejecutar(RegistrarFichaGroomingDTO dto) {
        ChecklistSalud checklist = new ChecklistSalud(
            dto.estadoPiel(),
            dto.estadoPelo(),
            dto.tieneParasitos(),
            Temperamento.de(dto.temperamento()),
            dto.observaciones()
        );

        FichaGrooming nuevaFicha = new FichaGrooming(
            dto.mascotaId(),
            dto.fechaIngreso(),
            dto.servicios(),
            checklist,
            dto.precio()
        );

        nuevaFicha.registrarDetallesIngreso(dto.indicacionesCliente(), dto.accesoriosIngreso());

        // Asignar el groomer si viene informado desde el DTO
        if (dto.groomerAsignado() != null && !dto.groomerAsignado().isBlank()) {
            nuevaFicha.asignarGroomer(dto.groomerAsignado());
        }

        FichaGrooming guardada = repository.guardar(nuevaFicha);

        return mapToRespuestaDTO(guardada);
    }

    private FichaGroomingRespuestaDTO mapToRespuestaDTO(FichaGrooming f) {
        return new FichaGroomingRespuestaDTO(
            f.getId(),
            f.getMascotaId(),
            f.getFechaIngreso(),
            f.getServicios(),
            f.getChecklist().estadoPiel(),
            f.getChecklist().estadoPelo(),
            f.getChecklist().tieneParasitos(),
            f.getChecklist().temperamento().valor(),
            f.getChecklist().observaciones(),
            f.getIndicacionesCliente(),
            f.getAccesoriosIngreso(),
            f.getGroomerAsignado(),
            f.getPrecio(),
            f.getEstado().obtenerNombre()
        );
    }
}