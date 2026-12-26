// infrastructure/persistence/FichaGroomingDatabaseAdapter.java
package com.shellpet.app.grooming.infrastructure.persistence;

import com.shellpet.app.grooming.domain.model.FichaGrooming;
import com.shellpet.app.grooming.domain.repository.FichaGroomingRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class FichaGroomingDatabaseAdapter implements FichaGroomingRepository {

    private final FichaGroomingJpaRepository jpaRepository;

    public FichaGroomingDatabaseAdapter(FichaGroomingJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public FichaGrooming guardar(FichaGrooming ficha) {
        FichaGroomingJpaEntity entity = FichaGroomingMapper.toEntity(ficha);
        FichaGroomingJpaEntity guardada = jpaRepository.save(entity);
        return FichaGroomingMapper.toDomain(guardada);
    }

    @Override
    public Optional<FichaGrooming> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(FichaGroomingMapper::toDomain);
    }

    @Override
    public List<FichaGrooming> obtenerHistorialPorMascota(Long mascotaId) {
        return jpaRepository.findByMascotaId(mascotaId)
                .stream()
                .map(FichaGroomingMapper::toDomain)
                .collect(Collectors.toList());
    }
}