package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.Vitaminizacion;
import com.shellpet.app.preventive_medicine.domain.repository.VitaminizacionRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class VitaminizacionDatabaseAdapter implements VitaminizacionRepository {

    private final VitaminizacionJpaRepository jpaRepository;

    public VitaminizacionDatabaseAdapter(VitaminizacionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Vitaminizacion guardar(Vitaminizacion vitaminizacion) {
        VitaminizacionJpaEntity entity = VitaminizacionMapper.toEntity(vitaminizacion);
        VitaminizacionJpaEntity saved = jpaRepository.save(entity);
        return VitaminizacionMapper.toDomain(saved);
    }

    @Override
    public List<Vitaminizacion> obtenerPorMascota(Long mascotaId) {
        return jpaRepository.findByMascotaIdOrderByFechaAplicacionDesc(mascotaId)
                .stream()
                .map(VitaminizacionMapper::toDomain)
                .collect(Collectors.toList());
    }
}