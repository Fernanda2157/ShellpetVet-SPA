package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.Desparasitacion;
import com.shellpet.app.preventive_medicine.domain.repository.DesparasitacionRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DesparasitacionDatabaseAdapter implements DesparasitacionRepository {

    private final DesparasitacionJpaRepository jpaRepository;

    public DesparasitacionDatabaseAdapter(DesparasitacionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Desparasitacion guardar(Desparasitacion desparasitacion) {
        DesparasitacionJpaEntity entity = DesparasitacionMapper.toEntity(desparasitacion);
        DesparasitacionJpaEntity saved = jpaRepository.save(entity);
        return DesparasitacionMapper.toDomain(saved);
    }

    @Override
    public List<Desparasitacion> obtenerPorMascota(Long mascotaId) {
        return jpaRepository.findByMascotaIdOrderByFechaAplicacionDesc(mascotaId)
                .stream()
                .map(DesparasitacionMapper::toDomain)
                .collect(Collectors.toList());
    }
}