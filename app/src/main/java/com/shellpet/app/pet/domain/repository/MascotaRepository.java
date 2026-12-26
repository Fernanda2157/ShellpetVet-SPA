// domain/repository/MascotaRepository.java
package com.shellpet.app.pet.domain.repository;

import com.shellpet.app.pet.domain.model.Mascota;

import java.util.List;
import java.util.Optional;

public interface MascotaRepository {
    Mascota guardar(Mascota mascota);
    Optional<Mascota> buscarPorId(Long id);
    List<Mascota> buscarPorClienteId(Long clienteId);
    List<Mascota> findAll();
}