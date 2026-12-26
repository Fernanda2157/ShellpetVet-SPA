package com.shellpet.app.pet.application.usecase;

import com.shellpet.app.pet.application.dto.MascotaRespuestaDTO;
import com.shellpet.app.pet.domain.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BuscarMascotasPorClienteUseCase {

    private final MascotaRepository repository;

    public BuscarMascotasPorClienteUseCase(MascotaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<MascotaRespuestaDTO> ejecutar(Long clienteId) {
        return repository.buscarPorClienteId(clienteId)
                .stream()
                .map(m -> new MascotaRespuestaDTO(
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
                ))
                .collect(Collectors.toList());
    }
}