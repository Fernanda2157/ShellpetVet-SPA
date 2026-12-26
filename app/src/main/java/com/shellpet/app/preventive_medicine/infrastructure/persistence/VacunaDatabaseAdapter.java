package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.RegistroVacuna;
import com.shellpet.app.preventive_medicine.domain.repository.RegistroVacunaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class VacunaDatabaseAdapter implements RegistroVacunaRepository {

    private final VacunaJpaRepository jpaRepository;

    public VacunaDatabaseAdapter(VacunaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public RegistroVacuna guardar(RegistroVacuna vacuna) {
        VacunaJpaEntity entity = VacunaMapper.toEntity(vacuna);
        VacunaJpaEntity guardada = jpaRepository.save(entity);
        return VacunaMapper.toDomain(guardada);
    }

    @Override
    public Optional<RegistroVacuna> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(VacunaMapper::toDomain);
    }

    @Override
    public List<RegistroVacuna> obtenerCarnetPorMascota(Long mascotaId) {
        return jpaRepository.findByMascotaIdOrderByFechaAplicacionDesc(mascotaId)
                .stream()
                .map(VacunaMapper::toDomain)
                .collect(Collectors.toList());
    }
}