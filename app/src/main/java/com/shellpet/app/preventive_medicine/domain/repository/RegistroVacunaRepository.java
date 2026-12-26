package com.shellpet.app.preventive_medicine.domain.repository;

import com.shellpet.app.preventive_medicine.domain.model.RegistroVacuna;
import java.util.List;
import java.util.Optional;

public interface RegistroVacunaRepository {
    RegistroVacuna guardar(RegistroVacuna vacuna);
    Optional<RegistroVacuna> buscarPorId(Long id);
    List<RegistroVacuna> obtenerCarnetPorMascota(Long mascotaId);
}