package com.shellpet.app.grooming.domain.repository;

import com.shellpet.app.grooming.domain.model.FichaGrooming;
import java.util.List;
import java.util.Optional;

public interface FichaGroomingRepository {
    FichaGrooming guardar(FichaGrooming ficha);
    Optional<FichaGrooming> buscarPorId(Long id);
    List<FichaGrooming> obtenerHistorialPorMascota(Long mascotaId);
}