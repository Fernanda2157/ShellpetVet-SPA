// application/usecase/ConsultarHistorialGroomingUseCase.java
package com.shellpet.app.grooming.application.usecase;

import com.shellpet.app.grooming.application.dto.FichaGroomingRespuestaDTO;
import com.shellpet.app.grooming.domain.repository.FichaGroomingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultarHistorialGroomingUseCase {

    private final FichaGroomingRepository repository;

    public ConsultarHistorialGroomingUseCase(FichaGroomingRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<FichaGroomingRespuestaDTO> ejecutar(Long mascotaId) {
        return repository.obtenerHistorialPorMascota(mascotaId)
                .stream()
                .map(f -> new FichaGroomingRespuestaDTO(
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
                ))
                .collect(Collectors.toList());
    }
}